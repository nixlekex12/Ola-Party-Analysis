package com.duowan.hiyo.soloshow.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@DontProguardClass
public final class ProfileSetData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_profile_set_switch")
    private boolean mSwitch;
    private final long uid;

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

    public ProfileSetData(long r1) {
        this.uid = r1;
    }

    public final boolean getMSwitch() {
        return this.mSwitch;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setMSwitch(boolean r2) {
        setValue("kvo_profile_set_switch", Boolean.valueOf(r2));
    }
}
