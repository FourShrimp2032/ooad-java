package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayDeque;
import java.util.Deque;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final Deque<MailInfo> infos = new ArrayDeque<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        if (templates == null || sender == null) {
            throw new IllegalArgumentException("templates and sender are required");
        }
        this.templates = templates;
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        if (info == null) {
            throw new IllegalArgumentException("info must not be null");
        }
        infos.addLast(info);
    }

    public int size() {
        return infos.size();
    }

    /**
     * Sends everything and empties the box. Returns how many letters were sent. A letter leaves the
     * box only after it was sent, so if sending fails the rest stay in the box and nothing is sent twice.
     */
    public int sendAll() {
        int sent = 0;
        while (!infos.isEmpty()) {
            sender.send(templates.create(infos.peekFirst()));
            infos.removeFirst();
            sent++;
        }
        return sent;
    }
}
