package com.yy.hiyo.im.session.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PartyResResultBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_party_response_result")
    private boolean result;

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

    public PartyResResultBean() {
    }

    public final boolean getResult() {
        return this.result;
    }

    public final void setResult(boolean r2) {
        setValue("kvo_party_response_result", Boolean.valueOf(r2));
    }
}
