package com.yy.hiyo.home.base.homepage.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NoticeShowData extends e {

    @NotNull
    public static final a Companion = null;
    private boolean hasShow;

    @KvoFieldAnnotation(name = "kvo_start_up_notice_show")
    @NotNull
    private NoticeMsgData msgData;

    @KvoFieldAnnotation(name = "kvo_start_up_home_page_show")
    private boolean pageShow;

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

    public NoticeShowData() {
        this.msgData = new NoticeMsgData();
    }

    public final boolean getHasShow() {
        return this.hasShow;
    }

    @NotNull
    public final NoticeMsgData getMsgData() {
        return this.msgData;
    }

    public final boolean getPageShow() {
        return this.pageShow;
    }

    public final void setHasShow(boolean r1) {
        this.hasShow = r1;
    }

    public final void setMsgData(@NotNull NoticeMsgData r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_start_up_notice_show", r2);
    }

    public final void setPageShow(boolean r2) {
        setValue("kvo_start_up_home_page_show", Boolean.valueOf(r2));
    }
}
