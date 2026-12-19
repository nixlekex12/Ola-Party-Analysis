package com.yy.appbase.http.utils;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.filestorage.b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class HagoCdnConfigUtils {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static volatile HashSet<String> sConfigSet;
    private static volatile boolean sIsInit;

    public static final class CdnConfigData {

        @SerializedName("config")
        @Nullable
        private final List<ConfigItem> list;

        public CdnConfigData(@Nullable List<ConfigItem> r1) {
            this.list = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CdnConfigData copy$default(CdnConfigData r0, List r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.list;
        L6:
            return r0.copy(r1);
        }

        @Nullable
        public final List<ConfigItem> component1() {
            return this.list;
        }

        @NotNull
        public final CdnConfigData copy(@Nullable List<ConfigItem> r2) {
            return new CdnConfigData(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof CdnConfigData) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.list, ((CdnConfigData) r4).list) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Nullable
        public final List<ConfigItem> getList() {
            return this.list;
        }

        public int hashCode() {
            List<ConfigItem> r0 = this.list;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @NotNull
        public String toString() {
            return "CdnConfigData(list=" + this.list + ')';
        }
    }

    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(String r0) {
            saveDataToLocal$lambda$7(r0);
        }

        private final HashSet<String> getSConfigSet() {
            if (HagoCdnConfigUtils.access$getSIsInit$cp() == true) goto L17;
            if (HagoCdnConfigUtils.access$getSConfigSet$cp().isEmpty() == false) goto L17;
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L8:
            if (HagoCdnConfigUtils.access$getSIsInit$cp() == true) goto L10;
            HagoCdnConfigUtils.access$setSConfigSet$cp(HagoCdnConfigUtils.Companion.initConfig());     // Catch: Throwable -> L13
            HagoCdnConfigUtils.access$setSIsInit$cp(true);     // Catch: Throwable -> L13
        L10:
            Unit r0 = Unit.a;     // Catch: Throwable -> L13
            monitor-exit(this);
        L17:
            return HagoCdnConfigUtils.access$getSConfigSet$cp();
        }

        private final HashSet<String> initConfig() {
            CdnConfigData r0 = (CdnConfigData) com.yy.base.utils.json.a.j(b.l().t(true, "hago_cdn_json_config"), CdnConfigData.class);
            if (r0 == null) goto L17;
            HashSet<String> r1 = new HashSet();
            List<ConfigItem> r2 = r0.getList();
            if (r2 == null) goto L15;
            Iterator<T> r3 = r2.iterator();
        L8:
            if (r3.hasNext() == false) goto L15;
            List<String> r4 = ((ConfigItem) r3.next()).getCdnList();
            if (r4 == null) goto L8;
            Iterator<T> r5 = r4.iterator();
        L13:
            if (r5.hasNext() == false) goto L8;
            r1.add((String) r5.next());
        L15:
            return r1;
        L17:
            return new HashSet();
        }

        private static final void saveDataToLocal$lambda$7(String r3) {
            b.l().D(true, r3, "hago_cdn_json_config");
        }

        public final boolean checkIsHagoCdn(@Nullable String r3) {
            HashSet<String> r0 = getSConfigSet();
            if (r0.isEmpty() == false) goto L7;
            return true;
        L7:
            return r.Y(r0, r3);
        }

        public final void saveDataToLocal(@Nullable final String r5) {
            if (TextUtils.isEmpty(r5) == true) goto L25;
            CdnConfigData r0 = (CdnConfigData) com.yy.base.utils.json.a.j(r5, CdnConfigData.class);
            if (r0 == null) goto L18;
            HashSet r1 = new HashSet();
            List<ConfigItem> r2 = r0.getList();
            if (r2 == null) goto L17;
            Iterator<T> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L17;
            List<String> r4 = ((ConfigItem) r3.next()).getCdnList();
            if (r4 == null) goto L10;
            Iterator<T> r6 = r4.iterator();
        L15:
            if (r6.hasNext() == false) goto L10;
            r1.add((String) r6.next());
        L17:
            HagoCdnConfigUtils.access$setSConfigSet$cp(r1);
        L18:
            u.A().execute(new a(r5));
            return;
        }
    }

    public static final class ConfigItem {

        @SerializedName("cdn_list")
        @Nullable
        private final List<String> cdnList;

        @SerializedName("provider")
        @NotNull
        private final String provider;

        public ConfigItem(@NotNull String r2, @Nullable List<String> r3) {
            Intrinsics.checkNotNullParameter(r2, "provider");
            this.provider = r2;
            this.cdnList = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConfigItem copy$default(ConfigItem r0, String r1, List r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.provider;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.cdnList;
        L9:
            return r0.copy(r1, r2);
        }

        @NotNull
        public final String component1() {
            return this.provider;
        }

        @Nullable
        public final List<String> component2() {
            return this.cdnList;
        }

        @NotNull
        public final ConfigItem copy(@NotNull String r2, @Nullable List<String> r3) {
            Intrinsics.checkNotNullParameter(r2, "provider");
            return new ConfigItem(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof ConfigItem) == true) goto L8;
            return false;
        L8:
            ConfigItem r6 = (ConfigItem) r5;
            if (Intrinsics.c(this.provider, r6.provider) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.cdnList, r6.cdnList) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final List<String> getCdnList() {
            return this.cdnList;
        }

        @NotNull
        public final String getProvider() {
            return this.provider;
        }

        public int hashCode() {
            int r0 = this.provider.hashCode() * 31;
            List<String> r1 = this.cdnList;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "ConfigItem(provider=" + this.provider + ", cdnList=" + this.cdnList + ')';
        }
    }

    static {
        Companion = new Companion(null);
        sConfigSet = new HashSet();
    }

    public HagoCdnConfigUtils() {
    }

    public static final /* synthetic */ HashSet access$getSConfigSet$cp() {
        return sConfigSet;
    }

    public static final /* synthetic */ boolean access$getSIsInit$cp() {
        return sIsInit;
    }

    public static final /* synthetic */ void access$setSConfigSet$cp(HashSet r0) {
        sConfigSet = r0;
    }

    public static final /* synthetic */ void access$setSIsInit$cp(boolean r0) {
        sIsInit = r0;
    }
}
