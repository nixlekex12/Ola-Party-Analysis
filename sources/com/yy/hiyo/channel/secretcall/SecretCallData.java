package com.yy.hiyo.channel.secretcall;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class SecretCallData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_secret_call_accept_info")
    @NotNull
    private AcceptInfo acceptInfo;

    @NotNull
    private String backChannelId;

    @KvoFieldAnnotation(name = "kvo_secret_real_match_info")
    @NotNull
    private CallMatchInfo callMatchInfo;

    @KvoFieldAnnotation(name = "kvo_secret_call_status")
    @NotNull
    private SecretCallMatchInfo matchInfo;

    @KvoFieldAnnotation(name = "kvo_secret_call_mini")
    private boolean showMiniWebView;
    private boolean webViewOpen;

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

    public SecretCallData() {
        this.matchInfo = new SecretCallMatchInfo();
        this.callMatchInfo = new CallMatchInfo();
        this.acceptInfo = new AcceptInfo();
        this.backChannelId = "";
    }

    @NotNull
    public final AcceptInfo getAcceptInfo() {
        return this.acceptInfo;
    }

    @NotNull
    public final String getBackChannelId() {
        return this.backChannelId;
    }

    @NotNull
    public final CallMatchInfo getCallMatchInfo() {
        return this.callMatchInfo;
    }

    @NotNull
    public final SecretCallMatchInfo getMatchInfo() {
        return this.matchInfo;
    }

    public final boolean getShowMiniWebView() {
        return this.showMiniWebView;
    }

    public final boolean getWebViewOpen() {
        return this.webViewOpen;
    }

    public final void setAcceptInfo(@NotNull AcceptInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_secret_call_accept_info", r2);
    }

    public final void setBackChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.backChannelId = r2;
    }

    public final void setCallMatchInfo(@NotNull CallMatchInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_secret_real_match_info", r2);
    }

    public final void setMatchInfo(@NotNull SecretCallMatchInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_secret_call_status", r2);
    }

    public final void setShowMiniWebView(boolean r2) {
        setValue("kvo_secret_call_mini", Boolean.valueOf(r2));
    }

    public final void setWebViewOpen(boolean r1) {
        this.webViewOpen = r1;
    }
}
