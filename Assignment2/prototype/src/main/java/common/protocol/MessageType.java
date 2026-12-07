package common.protocol;

/**
 * Every message type that travels between client and server.
 * Agreed by the whole team - do not rename or remove values.
 *
 * Client -> Server: GET_EQUIPMENT_LIST, UPDATE_STATUS
 * Server -> Client: EQUIPMENT_LIST, UPDATE_SUCCESS, UPDATE_CONFLICT, EQUIPMENT_UPDATED, ERROR
 */
public enum MessageType {
    /** payload: none */
    GET_EQUIPMENT_LIST,
    /** payload: java.util.ArrayList&lt;Equipment&gt; */
    EQUIPMENT_LIST,
    /** payload: StatusUpdateRequest */
    UPDATE_STATUS,
    /** payload: UpdateResult (status SUCCESS), sent only to the client that asked */
    UPDATE_SUCCESS,
    /** payload: UpdateResult (status CONFLICT), sent only to the client that asked */
    UPDATE_CONFLICT,
    /** payload: Equipment, broadcast to ALL clients after a successful update */
    EQUIPMENT_UPDATED,
    /** payload: String error text */
    ERROR
}
