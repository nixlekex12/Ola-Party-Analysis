package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class RequestPermissionMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "clickState")
    private int clickState;

    @Nullable
    private String myNick;
    private final int permissionType;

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

    public RequestPermissionMsg(int r1) {
        this.permissionType = r1;
        this.myNick = "";
    }

    public final int getClickState() {
        return this.clickState;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Nullable
    public final String getMyNick() {
        return this.myNick;
    }

    public final int getPermissionType() {
        return this.permissionType;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final void setClickState(int r2) {
        setValue("clickState", Integer.valueOf(r2));
    }

    public final void setMyNick(@Nullable String r1) {
        this.myNick = r1;
    }
}
