package com.yy.hiyo.im.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MtProfileData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_mt_profile_appeal_kvo")
    private int appealNum;

    @KvoFieldAnnotation(name = "key_mt_profile_appeal_rule_kvo")
    @NotNull
    private String appealRule;

    @KvoFieldAnnotation(name = "key_mt_profile_content_kvo")
    @Nullable
    private List<String> content;

    @KvoFieldAnnotation(name = "key_mt_profile_tag_kvo")
    @NotNull
    private List<String> tags;

    @Nullable
    private List<Integer> tagsId;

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

    public MtProfileData() {
        this.tags = new ArrayList();
        this.appealRule = "";
    }

    public final int getAppealNum() {
        return this.appealNum;
    }

    @NotNull
    public final String getAppealRule() {
        return this.appealRule;
    }

    @Nullable
    public final List<String> getContent() {
        return this.content;
    }

    @NotNull
    public final List<String> getTags() {
        return this.tags;
    }

    @Nullable
    public final List<Integer> getTagsId() {
        return this.tagsId;
    }

    public final void setAppealNum(int r2) {
        setValue("key_mt_profile_appeal_kvo", Integer.valueOf(r2));
    }

    public final void setAppealRule(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_mt_profile_appeal_rule_kvo", r2);
    }

    public final void setContent(@Nullable List<String> r2) {
        setValue("key_mt_profile_content_kvo", r2);
    }

    public final void setTags(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_mt_profile_tag_kvo", r2);
    }

    public final void setTagsId(@Nullable List<Integer> r1) {
        this.tagsId = r1;
    }
}
