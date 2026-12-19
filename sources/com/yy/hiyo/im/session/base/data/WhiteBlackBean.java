package com.yy.hiyo.im.session.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class WhiteBlackBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_channel_while_black_permission")
    private int permission;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public WhiteBlackBean() {
    }

    public final int getPermission() {
        return this.permission;
    }

    public final void setPermission(int r2) {
        setValue("kvo_channel_while_black_permission", Integer.valueOf(r2));
    }
}
