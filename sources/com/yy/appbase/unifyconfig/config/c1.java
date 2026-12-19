package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private List<GroupChatClassificationData> a;

    public static final class a extends com.google.gson.reflect.a<List<? extends GroupChatClassificationData>> {
        a() {
        }
    }

    public c1() {
    }

    @Nullable
    public final List<GroupChatClassificationData> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_CATEGORY_SETTING_GUIDE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        this.a = (List) com.yy.base.utils.json.a.k(r5, new a().getType());
        Integer r0 = null;
        String r1 = null;
        if (com.yy.base.utils.g.e() == false) goto L11;
        List<GroupChatClassificationData> r6 = this.a;
        if (r6 == null) goto L10;
        r1 = r6.toString();
    L10:
        com.yy.base.logger.m.l("ChannelCategorySettingGuideConfig", r1, new Object[0]);
        return;
    L11:
        Object[] r7 = new Object[1];
        List<GroupChatClassificationData> r3 = this.a;
        if (r3 == null) goto L14;
        r0 = Integer.valueOf(r3.size());
    L14:
        r7[0] = r0;
        com.yy.base.logger.m.l("ChannelCategorySettingGuideConfig", "%d!", r7);
    }
}
