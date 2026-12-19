package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class PkGameResource {
    String payload;
    String roomid;
    byte[] token;
    String tokenStr;
    String url;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.PkGameResource$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private String payload;
        private String roomid;
        private byte[] token;
        private String url;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ String access$000(Builder r0) {
            return r0.roomid;
        }

        static /* synthetic */ String access$002(Builder r0, String r1) {
            r0.roomid = r1;
            return r1;
        }

        static /* synthetic */ byte[] access$100(Builder r0) {
            return r0.token;
        }

        static /* synthetic */ byte[] access$102(Builder r0, byte[] r1) {
            r0.token = r1;
            return r1;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.url;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.url = r1;
            return r1;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.payload;
        }

        static /* synthetic */ String access$302(Builder r0, String r1) {
            r0.payload = r1;
            return r1;
        }

        public PkGameResource build() {
            return new PkGameResource(this, null);
        }

        public Builder payload(String r1) {
            this.payload = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }

        public Builder token(byte[] r1) {
            this.token = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    private PkGameResource(Builder r2) {
        this.roomid = Builder.access$000(r2);
        setToken(Builder.access$100(r2));
        this.url = Builder.access$200(r2);
        this.payload = Builder.access$300(r2);
    }

    /* synthetic */ PkGameResource(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(PkGameResource r2) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r2.getRoomid());
        Builder.access$102(r0, r2.getToken());
        Builder.access$202(r0, r2.getUrl());
        Builder.access$302(r0, r2.getPayload());
        return r0;
    }

    public String getPayload() {
        return this.payload;
    }

    public String getRoomid() {
        return this.roomid;
    }

    public byte[] getToken() {
        return this.token;
    }

    public String getUrl() {
        return this.url;
    }

    public void setToken(byte[] r1) {
        this.token = r1;
    }
}
