package com.yy.hiyo.user.profile.bean;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.base.bean.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChannelExtInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "category")
    @Nullable
    private GroupChatClassificationData category;

    @KvoFieldAnnotation(name = "rawChannels")
    @Nullable
    private z familyInfo;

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

    public ChannelExtInfo() {
    }

    @Nullable
    public final GroupChatClassificationData getCategory() {
        return this.category;
    }

    @Nullable
    public final z getFamilyInfo() {
        return this.familyInfo;
    }

    public final void setCategory(@Nullable GroupChatClassificationData r1) {
        this.category = r1;
    }

    public final void setFamilyInfo(@Nullable z r1) {
        this.familyInfo = r1;
    }
}
