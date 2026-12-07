package common.protocol;

import java.io.Serializable;

/** The only object type sent over OCSF in both directions. */
public class Message implements Serializable {
    private static final long serialVersionUID = 1L;

    private final MessageType type;
    private final Serializable payload;

    public Message(MessageType type, Serializable payload) {
        this.type = type;
        this.payload = payload;
    }

    public Message(MessageType type) {
        this(type, null);
    }

    public MessageType getType() { return type; }
    public Serializable getPayload() { return payload; }

    @Override
    public String toString() {
        return "Message[" + type + "]";
    }
}
