package com.yy.hiyo.channel.component.categorysettingguide;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class CategoryStatusKvoData extends e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private GroupChatClassificationData categoryData;

    @KvoFieldAnnotation(name = "categoryState")
    private boolean isSelect;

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

    public CategoryStatusKvoData() {
        this.isSelect = true;
    }

    @Nullable
    public final GroupChatClassificationData getCategoryData() {
        return this.categoryData;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setCategoryData(@Nullable GroupChatClassificationData r1) {
        this.categoryData = r1;
    }

    public final void setSelect(boolean r2) {
        setValue("categoryState", Boolean.valueOf(r2));
    }
}
