package com.yy.hiyo.game.framework.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class EmojiBean {
    private String dressUpEmojiUrl;
    private String dressUpResourceUrl;
    private int id;

    @SerializedName("resource_url")
    private String resourceUrl;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private String b;
        private String c;
        private String d;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ int b(b r0, int r1) {
            r0.a = r1;
            return r1;
        }

        static /* synthetic */ String c(b r0) {
            return r0.b;
        }

        static /* synthetic */ String d(b r0, String r1) {
            r0.b = r1;
            return r1;
        }

        static /* synthetic */ String e(b r0) {
            return r0.c;
        }

        static /* synthetic */ String f(b r0, String r1) {
            r0.c = r1;
            return r1;
        }

        static /* synthetic */ String g(b r0, String r1) {
            r0.d = r1;
            return r1;
        }

        public EmojiBean h() {
            return new EmojiBean(this, null);
        }

        public b i(int r1) {
            this.a = r1;
            return this;
        }
    }

    private EmojiBean(b r2) {
        setId(b.a(r2));
        setResourceUrl(b.c(r2));
        setDressUpResourceUrl(b.e(r2));
        setDressUpEmojiUrl(this.dressUpEmojiUrl);
    }

    /* synthetic */ EmojiBean(b r1, a r2) {
        this(r1);
    }

    public static b newBuilder() {
        return new b(null);
    }

    public static b newBuilder(EmojiBean r2) {
        b r0 = new b(null);
        b.b(r0, r2.getId());
        b.d(r0, r2.getResourceUrl());
        b.f(r0, r2.getDressUpResourceUrl());
        b.g(r0, r2.getDressUpEmojiUrl());
        return r0;
    }

    public String getDressUpEmojiUrl() {
        return this.dressUpEmojiUrl;
    }

    public String getDressUpResourceUrl() {
        return this.dressUpResourceUrl;
    }

    public int getId() {
        return this.id;
    }

    public String getResourceUrl() {
        return this.resourceUrl;
    }

    public void setDressUpEmojiUrl(String r1) {
        this.dressUpEmojiUrl = r1;
    }

    public void setDressUpResourceUrl(String r1) {
        this.dressUpResourceUrl = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setResourceUrl(String r1) {
        this.resourceUrl = r1;
    }
}
