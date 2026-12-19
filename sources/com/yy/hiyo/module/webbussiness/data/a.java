package com.yy.hiyo.module.webbussiness.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @SerializedName("areas")
    @Nullable
    private List<C2164a> a;

    @SerializedName("showDebugAreaView")
    private boolean b;

    /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.data.a$a, reason: collision with other inner class name */
    public static final class C2164a {

        @SerializedName("left")
        private float a;

        @SerializedName("top")
        private float b;

        @SerializedName("width")
        private float c;

        @SerializedName("height")
        private float d;

        public C2164a() {
        }

        public final float a() {
            return this.d;
        }

        public final float b() {
            return this.a;
        }

        public final float c() {
            return this.b;
        }

        public final float d() {
            return this.c;
        }
    }

    public a() {
    }

    public final boolean a() {
        return this.b;
    }

    @Nullable
    public final List<C2164a> b() {
        return this.a;
    }
}
