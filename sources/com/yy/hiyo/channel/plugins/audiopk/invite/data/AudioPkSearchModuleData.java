package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.list.KvoPageList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkSearchModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "curSearchContent")
    @NotNull
    private String curSearchContent;

    @NotNull
    private final KvoPageList<j> roomSearchResultList;

    @NotNull
    private final KvoPageList<k> userSearchResultList;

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

    public AudioPkSearchModuleData() {
        this.curSearchContent = "";
        this.roomSearchResultList = new KvoPageList();
        this.userSearchResultList = new KvoPageList();
    }

    @NotNull
    public final String getCurSearchContent() {
        return this.curSearchContent;
    }

    @NotNull
    public final KvoPageList<j> getRoomSearchResultList() {
        return this.roomSearchResultList;
    }

    @NotNull
    public final KvoPageList<k> getUserSearchResultList() {
        return this.userSearchResultList;
    }

    public final void setCurSearchContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.curSearchContent = r2;
    }
}
