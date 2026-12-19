package com.yy.hiyo.channel.base.bean;

import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoveryChannelParams {

    @NotNull
    private final From a;

    public static final enum From extends Enum<From> {
        private static final /* synthetic */ From[] $VALUES = null;
        public static final From CHANNEL_LIST_TAB_MODULE = null;
        public static final From CHANNEL_SEARCH = null;
        public static final From CONTACT_GROUP_PAGE = null;
        public static final From CRAWLER_GROUP_TOP_BAR = null;
        public static final From HOME_DISCOVER_GROUP = null;
        public static final From HOME_DISCOVER_PEOPLE = null;
        public static final From HOME_SEARCG_RECOMMEND = null;
        public static final From IM_SESSION = null;
        public static final From IM_TAB = null;
        public static final From IM_TOP_BAR = null;
        public static final From PROFILE_PAGE = null;
        public static final From PROFILE_SECOND_PAGE = null;
        public static final From TODAY_LIST_CHANNEL_RECOMMEND = null;
        private final int index;

        private static final /* synthetic */ From[] $values() {
            return new From[]{IM_SESSION, IM_TOP_BAR, CONTACT_GROUP_PAGE, CHANNEL_LIST_TAB_MODULE, CRAWLER_GROUP_TOP_BAR, CHANNEL_SEARCH, HOME_DISCOVER_GROUP, HOME_SEARCG_RECOMMEND, HOME_DISCOVER_PEOPLE, PROFILE_PAGE, PROFILE_SECOND_PAGE, TODAY_LIST_CHANNEL_RECOMMEND, IM_TAB};
        }

        static {
            IM_SESSION = new From("IM_SESSION", 0, 1);
            IM_TOP_BAR = new From("IM_TOP_BAR", 1, 2);
            CONTACT_GROUP_PAGE = new From("CONTACT_GROUP_PAGE", 2, 3);
            CHANNEL_LIST_TAB_MODULE = new From("CHANNEL_LIST_TAB_MODULE", 3, 4);
            CRAWLER_GROUP_TOP_BAR = new From("CRAWLER_GROUP_TOP_BAR", 4, 5);
            CHANNEL_SEARCH = new From("CHANNEL_SEARCH", 5, 6);
            HOME_DISCOVER_GROUP = new From("HOME_DISCOVER_GROUP", 6, 101);
            HOME_SEARCG_RECOMMEND = new From("HOME_SEARCG_RECOMMEND", 7, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
            HOME_DISCOVER_PEOPLE = new From("HOME_DISCOVER_PEOPLE", 8, 103);
            PROFILE_PAGE = new From("PROFILE_PAGE", 9, 201);
            PROFILE_SECOND_PAGE = new From("PROFILE_SECOND_PAGE", 10, 202);
            TODAY_LIST_CHANNEL_RECOMMEND = new From("TODAY_LIST_CHANNEL_RECOMMEND", 11, 203);
            IM_TAB = new From("IM_TAB", 12, MaxErrorCodes.NO_FILL);
            $VALUES = $values();
        }

        private From(String r1, int r2, int r3) {
            super(r1, r2);
            this.index = r3;
        }

        public static From valueOf(String r1) {
            return (From) Enum.valueOf(From.class, r1);
        }

        public static From[] values() {
            return (From[]) $VALUES.clone();
        }

        public final int getIndex() {
            return this.index;
        }
    }

    public DiscoveryChannelParams(@NotNull From r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        this.a = r2;
    }

    @NotNull
    public final From a() {
        return this.a;
    }
}
