package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class SwitchLBSMsg extends BaseImMsg implements d {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "clickState")
    private int clickState;

    @Nullable
    private String myNick;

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

    public SwitchLBSMsg() {
        this.myNick = "";
    }

    public final int getClickState() {
        return this.clickState;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @Nullable
    public final String getMyNick() {
        return this.myNick;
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
