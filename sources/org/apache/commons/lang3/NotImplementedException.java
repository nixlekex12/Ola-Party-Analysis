package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes10.dex */
public class NotImplementedException extends UnsupportedOperationException {
    private static final long serialVersionUID = 20131021;
    private final String code;

    public NotImplementedException(String r2) {
        this(r2, null);
    }

    public NotImplementedException(String r1, String r2) {
        super(r1);
        this.code = r2;
    }

    public NotImplementedException(String r2, Throwable r3) {
        this(r2, r3, null);
    }

    public NotImplementedException(String r1, Throwable r2, String r3) {
        super(r1, r2);
        this.code = r3;
    }

    public NotImplementedException(Throwable r2) {
        this(r2, null);
    }

    public NotImplementedException(Throwable r1, String r2) {
        super(r1);
        this.code = r2;
    }

    public String getCode() {
        return this.code;
    }
}
