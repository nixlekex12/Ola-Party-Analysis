package com.yy.hiyo.channel.component.redpoint;

import android.content.SharedPreferences;
import com.yy.base.g;
import com.yy.base.utils.g1;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final enum ChannelRedPointManager extends Enum<ChannelRedPointManager> {
    private static final /* synthetic */ ChannelRedPointManager[] $VALUES = null;
    public static final ChannelRedPointManager INSTANCE = null;
    private final SharedPreferences mLastReadSp;
    private final SharedPreferences mSp;

    static {
        ChannelRedPointManager r0 = new ChannelRedPointManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new ChannelRedPointManager[]{r0};
    }

    private ChannelRedPointManager(String r4, int r5) {
        super(r4, r5);
        g1 r6 = g1.a;
        this.mSp = r6.f(g.b, "tag_room_plugin_activity", 0, true);
        this.mLastReadSp = r6.f(g.b, "last_tag_room_plugin_activity", 0, true);
    }

    public static ChannelRedPointManager valueOf(String r1) {
        return (ChannelRedPointManager) Enum.valueOf(ChannelRedPointManager.class, r1);
    }

    public static ChannelRedPointManager[] values() {
        return (ChannelRedPointManager[]) $VALUES.clone();
    }

    public boolean checkAllReadState(boolean r5) {
        Iterator<Map.Entry<String, ?>> r0 = this.mSp.getAll().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        Map.Entry<String, ?> r1 = r0.next();
        if ((r1.getValue() instanceof Boolean) == false) goto L4;
        if (((Boolean) r1.getValue()).equals(Boolean.valueOf(r5)) == true) goto L4;
        return ((Boolean) r1.getValue()).booleanValue();
    L17:
        return r5;
    }

    public boolean checkKey(int r2, boolean r3) {
        String r4 = String.valueOf(r2);
        if (this.mSp.contains(r4) == true) goto L7;
        this.mSp.edit().putBoolean(r4, r3).apply();
        return r3;
    L7:
        return this.mSp.getBoolean(r4, r3);
    }

    public boolean hasNewUnRead() {
        Iterator<Map.Entry<String, ?>> r0 = this.mSp.getAll().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<String, ?> r1 = r0.next();
        if ((r1.getValue() instanceof Boolean) == false) goto L4;
        boolean r2 = ((Boolean) r1.getValue()).booleanValue();
        boolean r3 = this.mLastReadSp.getBoolean(r1.getKey(), true);
        if (r2 == true) goto L4;
        if (r3 == false) goto L4;
        return true;
    L11:
        return false;
    }

    public void onPanelShow() {
        Set<Map.Entry<String, ?>> r0 = this.mSp.getAll().entrySet();
        this.mLastReadSp.getAll().clear();
        Iterator<Map.Entry<String, ?>> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<String, ?> r2 = r1.next();
        if ((r2.getValue() instanceof Boolean) == false) goto L4;
        this.mLastReadSp.edit().putBoolean(r2.getKey(), ((Boolean) r2.getValue()).booleanValue()).apply();
        goto L4
    }

    public void setKey(int r3, boolean r4) {
        this.mSp.edit().putBoolean(String.valueOf(r3), r4).apply();
        if (r4 == false) goto L6;
        this.mLastReadSp.edit().putBoolean(String.valueOf(r3), true).apply();
        return;
    }
}
