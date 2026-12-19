package com.yy.hiyo.teamup.list.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FilterItemBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_arrow_up")
    private boolean arrowUp;

    @KvoFieldAnnotation(name = "kvo_category_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<FilterCategoryBean> categoryList;

    @NotNull
    private String curText;

    @Nullable
    private String gid;

    @KvoFieldAnnotation(name = "kvo_select_change")
    private boolean selectChange;

    @NotNull
    private final Type type;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type GAME = null;
        public static final Type GENDER = null;
        public static final Type MATCH = null;
        public static final Type NONE = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{NONE, GAME, GENDER, MATCH};
        }

        static {
            NONE = new Type("NONE", 0);
            GAME = new Type("GAME", 1);
            GENDER = new Type("GENDER", 2);
            MATCH = new Type("MATCH", 3);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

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

    /* JADX WARN: Multi-variable type inference failed */
    public FilterItemBean() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FilterItemBean(@NotNull Type r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.type = r2;
        this.categoryList = new com.yy.base.event.kvo.list.a(this, "kvo_category_list");
        this.curText = "";
        this.gid = "";
    }

    public /* synthetic */ FilterItemBean(Type r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = Type.NONE;
    L5:
        this(r1);
    }

    @NotNull
    public final FilterItemBean copy() {
        FilterItemBean r0 = new FilterItemBean(this.type);
        r0.setArrowUp(this.arrowUp);
        r0.curText = this.curText;
        r0.gid = this.gid;
        Iterator<FilterCategoryBean> r1 = this.categoryList.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        FilterCategoryBean r2 = r1.next();
        r0.categoryList.add(r2.copy());
        goto L4
    L6:
        return r0;
    }

    public final boolean getArrowUp() {
        return this.arrowUp;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<FilterCategoryBean> getCategoryList() {
        return this.categoryList;
    }

    @NotNull
    public final String getCurText() {
        return this.curText;
    }

    @Nullable
    public final String getGid() {
        return this.gid;
    }

    public final boolean getSelectChange() {
        return this.selectChange;
    }

    @Nullable
    public final FilterContentBean getSelectedItem() {
        FilterCategoryBean r0 = (FilterCategoryBean) r.j0(this.categoryList);
        FilterContentBean r1 = null;
        if (r0 == null) goto L17;
        com.yy.base.event.kvo.list.a<FilterContentBean> r2 = r0.getContentList();
        if (r2 == null) goto L18;
        Iterator<FilterContentBean> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L13;
        FilterContentBean r4 = r3.next();
        if (r4.isSelect() == false) goto L8;
        r1 = r4;
    L13:
        return r1;
    L18:
        return null;
    L17:
        return null;
    }

    @NotNull
    public final List<FilterContentBean> getSelectedItems() {
        ArrayList r0 = new ArrayList();
        Iterator<FilterCategoryBean> r1 = this.categoryList.iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        Iterator<FilterContentBean> r2 = r1.next().getContentList().iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        FilterContentBean r3 = r2.next();
        if (r3.isSelect() == false) goto L7;
        Intrinsics.checkNotNullExpressionValue(r3, "bean");
        r0.add(r3);
        goto L7
    L11:
        m.l(com.yy.appbase.extensions.b.a(this), "getSelectedItems: " + r0, new Object[0]);
        return r0;
    }

    @NotNull
    public final Map<String, String> getSelectedMap() {
        LinkedHashMap r0 = new LinkedHashMap();
        StringBuffer r1 = new StringBuffer();
        Iterator<FilterCategoryBean> r2 = this.categoryList.iterator();
    L3:
        boolean r4 = false;
        if (r2.hasNext() == false) goto L22;
        FilterCategoryBean r3 = r2.next();
        r1.setLength(0);
        Iterator<FilterContentBean> r5 = r3.getContentList().iterator();
    L6:
        boolean r7 = true;
        if (r5.hasNext() == false) goto L18;
        FilterContentBean r6 = r5.next();
        if (r6.isSelect() == false) goto L6;
        if (r1.length() > 0) goto L14;
        r7 = false;
    L14:
        if (r7 == false) goto L16;
        r1.append(",");
    L16:
        r1.append(r6.getFiled());
        goto L6
    L18:
        if (r1.length() <= 0) goto L20;
        r4 = true;
    L20:
        if (r4 == false) goto L3;
        String r8 = r3.getField();
        String r9 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "buffer.toString()");
        r0.put(r8, r9);
        goto L3
    L22:
        m.l(com.yy.appbase.extensions.b.a(this), "getSelectedMap: " + r0, new Object[0]);
        return r0;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final boolean hasSelect() {
        Iterator<FilterCategoryBean> r0 = this.categoryList.iterator();
    L3:
        Object r4 = null;
        if (r0.hasNext() == false) goto L16;
        FilterCategoryBean r1 = r0.next();
        Iterator<FilterContentBean> r5 = r1.getContentList().iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        FilterContentBean r6 = r5.next();
        if (r6.isSelect() == false) goto L7;
        r4 = r6;
    L11:
        if (r4 == null) goto L13;
        boolean r7 = true;
    L14:
        if (r7 == false) goto L3;
        r4 = r1;
        goto L16
    L13:
        r7 = false;
    L16:
        if (r4 != null) goto L28;
        return false;
    L28:
        return true;
    }

    public final void notifySelectChange() {
        notifyKvoEvent("kvo_select_change");
    }

    public final void setArrowUp(boolean r2) {
        setValue("kvo_arrow_up", Boolean.valueOf(r2));
    }

    public final void setCurText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.curText = r2;
    }

    public final void setGid(@Nullable String r1) {
        this.gid = r1;
    }

    public final void setSelectChange(boolean r1) {
        this.selectChange = r1;
    }
}
