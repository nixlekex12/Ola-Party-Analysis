package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomRank extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_avatars")
    @NotNull
    private List<String> avatars;

    @KvoFieldAnnotation(name = "kvo_is_valid")
    private boolean isValid;

    @KvoFieldAnnotation(name = "kvo_rankH5")
    @NotNull
    private String rankH5;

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

    public RoomRank() {
        this.avatars = new ArrayList();
        this.rankH5 = "";
    }

    @NotNull
    public final List<String> getAvatars() {
        return this.avatars;
    }

    @NotNull
    public final String getRankH5() {
        return this.rankH5;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public final void setAvatars(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_avatars", r2);
    }

    public final void setRankH5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_rankH5", r2);
    }

    public final void setValid(boolean r2) {
        setValue("kvo_is_valid", Boolean.valueOf(r2));
    }

    @NotNull
    public String toString() {
        return "{avatars = " + this.avatars + ",rankH5 = " + this.rankH5 + ",isValid = " + this.isValid + ",}";
    }
}
