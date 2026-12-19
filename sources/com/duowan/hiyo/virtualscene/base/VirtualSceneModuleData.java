package com.duowan.hiyo.virtualscene.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualSceneModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "party3dLoadTips")
    @NotNull
    private String party3dLoadTips;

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

    public VirtualSceneModuleData() {
        this.party3dLoadTips = "";
    }

    @NotNull
    public final String getParty3dLoadTips() {
        return this.party3dLoadTips;
    }

    public final void setParty3dLoadTips(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("party3dLoadTips", r2);
    }
}
