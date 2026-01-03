package core;

public enum statusCode {
    SUCCESS(200,"The Request succeeded"),
    CREATED(201,"A NEW RESOURCE WAS CREATED"),
    BAD_REQUEST(400,"Missing the requried field name"),
    UNAUTHORZED(401,"Invalid access token"),
    NOT_FOUND(404,"Cannot find a request"),
    NO_CONTENT(204,"No content send response body");
    public final int code;
    public final String msg;
    statusCode(int code, String msg){
        this.code=code;
        this.msg= msg;
    }
}
