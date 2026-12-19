package com.yy.hiyo.channel.plugins.radio.paidlive;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class TicketNoticeEvent extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "notice")
    @NotNull
    private k notice;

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

    public TicketNoticeEvent() {
        this.notice = new k("", 0);
    }

    @NotNull
    public final k getNotice() {
        return this.notice;
    }

    public final void setNotice(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("notice", r2);
    }
}
