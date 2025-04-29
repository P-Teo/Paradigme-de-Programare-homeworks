#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/ipc.h>
#include <sys/msg.h>
#include <regex.h>

// Struct pt mesaj
struct mesg_buffer {
    long mesg_type;
    char mesg_text[4096];
} message;

int main() {
    key_t key;
    int msgid;
    FILE *output_file;

    // Creez key
    key = ftok("message_queue_name", 'B');
    if (key == -1) {
        perror("ftok");
        exit(1);
    }

    // Creez coada de mesaje
    msgid = msgget(key, 0666 | IPC_CREAT);
    if (msgid == -1) {
        perror("msgget");
        exit(1);
    }

    // Primesc mesajul
    if (msgrcv(msgid, &message, sizeof(message.mesg_text), 0, 0) == -1) {
        perror("msgrcv");
        exit(1);
    }

    printf("Data Received:\n%s\n", message.mesg_text);

    // Validare cu regex
    regex_t regex;
    int reti;

    // Regex  pentru a verifica <h1> si <p>
    reti = regcomp(&regex, "<h1>.*?</h1>|<p>.*?</p>", REG_EXTENDED);
    if (reti) {
        fprintf(stderr, "Could not compile regex\n");
        exit(1);
    }

    // Verific mesaj
    reti = regexec(&regex, message.mesg_text, 0, NULL, 0);
    if (!reti) {
        printf("Regex match. Writing to output.html\n");

        // Scriu în fișier
        output_file = fopen("output.html", "w");
        if (output_file == NULL) {
            perror("fopen");
            exit(1);
        }
        fprintf(output_file, "%s", message.mesg_text);
        fclose(output_file);
    } else if (reti == REG_NOMATCH) {
        printf("No match found for regex.\n");
    } else {
        char msgbuf[100];
        regerror(reti, &regex, msgbuf, sizeof(msgbuf));
        fprintf(stderr, "Regex match failed: %s\n", msgbuf);
    }

    regfree(&regex);

    // sterg coadă
    msgctl(msgid, IPC_RMID, NULL);

    return 0;
}


// export QT_QPA_PLATFORM=wayland
//python3 /home/m3teodora/Documents/L5/main.py
//gcc receiver.c -o receiver
// ./receiver
