package retrofit2;

/* JADX INFO: loaded from: classes12.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient p<?> response;

    public HttpException(p<?> r2) {
        super(getMessage(r2));
        this.code = r2.b();
        this.message = r2.f();
        this.response = r2;
    }

    private static String getMessage(p<?> r2) {
        s.b(r2, "response == null");
        return "HTTP " + r2.b() + " " + r2.f();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public p<?> response() {
        return this.response;
    }
}
