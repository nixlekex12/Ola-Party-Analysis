package com.yy.hiyo.teamup.list.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FilterCategoryBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_filter_category_content_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<FilterContentBean> contentList;

    @NotNull
    private String field;

    @NotNull
    private String fieldType;

    @KvoFieldAnnotation(name = "kvo_filter_category_text")
    @NotNull
    private String text;

    @NotNull
    private FilterItemBean.Type type;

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

    public FilterCategoryBean() {
        this.type = FilterItemBean.Type.NONE;
        this.field = "";
        this.text = "";
        this.fieldType = "";
        this.contentList = new com.yy.base.event.kvo.list.a(this, "kvo_filter_category_content_list");
    }

    @NotNull
    public final FilterCategoryBean copy() {
        FilterCategoryBean r0 = new FilterCategoryBean();
        r0.type = this.type;
        r0.field = this.field;
        r0.setText(this.text);
        r0.fieldType = this.fieldType;
        Iterator<FilterContentBean> r1 = this.contentList.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        FilterContentBean r2 = r1.next();
        r0.contentList.add(r2.copy());
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<FilterContentBean> getContentList() {
        return this.contentList;
    }

    @NotNull
    public final String getField() {
        return this.field;
    }

    @NotNull
    public final String getFieldType() {
        return this.fieldType;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final FilterItemBean.Type getType() {
        return this.type;
    }

    public final void setField(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.field = r2;
    }

    public final void setFieldType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.fieldType = r2;
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_filter_category_text", r2);
    }

    public final void setType(@NotNull FilterItemBean.Type r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.type = r2;
    }
}
