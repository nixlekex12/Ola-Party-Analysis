package com.yy.hiyo.matchlistbase.tag;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchTagsData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_tags_config_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> configTagList;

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

    public MatchTagsData() {
        this.configTagList = new com.yy.base.event.kvo.list.a(this, "kvo_tags_config_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getConfigTagList() {
        return this.configTagList;
    }
}
