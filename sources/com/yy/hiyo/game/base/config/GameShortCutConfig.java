package com.yy.hiyo.game.base.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameShortCutConfig extends a {

    @NotNull
    private final String TAG;

    @Nullable
    private Config config;

    @Keep
    public static final class Condition {
        private final int count;
        private final boolean disable;

        @NotNull
        private final String gid;
        private final int time;

        public Condition(@NotNull String r2, int r3, int r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            this.gid = r2;
            this.count = r3;
            this.time = r4;
            this.disable = r5;
        }

        public /* synthetic */ Condition(String r1, int r2, int r3, boolean r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 8) == 0) goto L5;
            r4 = false;
        L5:
            this(r1, r2, r3, r4);
        }

        public static /* synthetic */ Condition copy$default(Condition r0, String r1, int r2, int r3, boolean r4, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r1 = r0.gid;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r2 = r0.count;
        L9:
            if ((r5 & 4) == 0) goto L12;
            r3 = r0.time;
        L12:
            if ((r5 & 8) == 0) goto L15;
            r4 = r0.disable;
        L15:
            return r0.copy(r1, r2, r3, r4);
        }

        @NotNull
        public final String component1() {
            return this.gid;
        }

        public final int component2() {
            return this.count;
        }

        public final int component3() {
            return this.time;
        }

        public final boolean component4() {
            return this.disable;
        }

        @NotNull
        public final Condition copy(@NotNull String r2, int r3, int r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            return new Condition(r2, r3, r4, r5);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Condition) == true) goto L8;
            return false;
        L8:
            Condition r6 = (Condition) r5;
            if (Intrinsics.c(this.gid, r6.gid) == true) goto L12;
            return false;
        L12:
            if (this.count == r6.count) goto L15;
            return false;
        L15:
            if (this.time == r6.time) goto L18;
            return false;
        L18:
            if (this.disable == r6.disable) goto L20;
            return false;
        L20:
            return true;
        }

        public final int getCount() {
            return this.count;
        }

        public final boolean getDisable() {
            return this.disable;
        }

        @NotNull
        public final String getGid() {
            return this.gid;
        }

        public final int getTime() {
            return this.time;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int r0 = ((((this.gid.hashCode() * 31) + this.count) * 31) + this.time) * 31;
            boolean r1 = this.disable;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return r0 + r2;
        }

        @NotNull
        public String toString() {
            return "Condition(gid='" + this.gid + "', count=" + this.count + ", time=" + this.time + ", disable=" + this.disable + ')';
        }
    }

    private static final class Config {

        @SerializedName("condition")
        @Nullable
        private List<Condition> condition;

        @SerializedName("dialog_days")
        private int dialogDays;

        @SerializedName("text")
        @Nullable
        private List<Text> text;

        @SerializedName("tip_delay")
        private long tipDelay;

        public Config() {
            this.tipDelay = 3000;
            this.dialogDays = 3;
        }

        @Nullable
        public final List<Condition> getCondition() {
            return this.condition;
        }

        public final int getDialogDays() {
            return this.dialogDays;
        }

        @Nullable
        public final List<Text> getText() {
            return this.text;
        }

        public final long getTipDelay() {
            return this.tipDelay;
        }

        public final void setCondition(@Nullable List<Condition> r1) {
            this.condition = r1;
        }

        public final void setDialogDays(int r1) {
            this.dialogDays = r1;
        }

        public final void setText(@Nullable List<Text> r1) {
            this.text = r1;
        }

        public final void setTipDelay(long r1) {
            this.tipDelay = r1;
        }
    }

    @Keep
    public static final class Text {

        @NotNull
        private final String btn1;

        @NotNull
        private final String btn2;

        @NotNull
        private final String lang;

        @NotNull
        private final String msg;

        @NotNull
        private final String tip;

        public Text(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r2, "lang");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "btn1");
            Intrinsics.checkNotNullParameter(r5, "btn2");
            Intrinsics.checkNotNullParameter(r6, "tip");
            this.lang = r2;
            this.msg = r3;
            this.btn1 = r4;
            this.btn2 = r5;
            this.tip = r6;
        }

        public static /* synthetic */ Text copy$default(Text r3, String r4, String r5, String r6, String r7, String r8, int r9, Object r10) {
            if ((r9 & 1) == 0) goto L6;
            r4 = r3.lang;
        L6:
            if ((r9 & 2) == 0) goto L8;
            r5 = r3.msg;
        L8:
            String r11 = r5;
            if ((r9 & 4) == 0) goto L11;
            r6 = r3.btn1;
        L11:
            String r0 = r6;
            if ((r9 & 8) == 0) goto L14;
            r7 = r3.btn2;
        L14:
            String r1 = r7;
            if ((r9 & 16) == 0) goto L17;
            r8 = r3.tip;
        L17:
            String r12 = r4;
            return r3.copy(r12, r11, r0, r1, r8);
        }

        @NotNull
        public final String component1() {
            return this.lang;
        }

        @NotNull
        public final String component2() {
            return this.msg;
        }

        @NotNull
        public final String component3() {
            return this.btn1;
        }

        @NotNull
        public final String component4() {
            return this.btn2;
        }

        @NotNull
        public final String component5() {
            return this.tip;
        }

        @NotNull
        public final Text copy(@NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "lang");
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r10, "btn1");
            Intrinsics.checkNotNullParameter(r11, "btn2");
            Intrinsics.checkNotNullParameter(r12, "tip");
            return new Text(r8, r9, r10, r11, r12);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Text) == true) goto L8;
            return false;
        L8:
            Text r6 = (Text) r5;
            if (Intrinsics.c(this.lang, r6.lang) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.msg, r6.msg) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.btn1, r6.btn1) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.btn2, r6.btn2) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.tip, r6.tip) == true) goto L23;
            return false;
        L23:
            return true;
        }

        @NotNull
        public final String getBtn1() {
            return this.btn1;
        }

        @NotNull
        public final String getBtn2() {
            return this.btn2;
        }

        @NotNull
        public final String getLang() {
            return this.lang;
        }

        @NotNull
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final String getTip() {
            return this.tip;
        }

        public int hashCode() {
            return (((((((this.lang.hashCode() * 31) + this.msg.hashCode()) * 31) + this.btn1.hashCode()) * 31) + this.btn2.hashCode()) * 31) + this.tip.hashCode();
        }

        @NotNull
        public String toString() {
            return "Text(lang=" + this.lang + ", msg=" + this.msg + ", btn1=" + this.btn1 + ", btn2=" + this.btn2 + ", tip=" + this.tip + ')';
        }
    }

    public GameShortCutConfig() {
        this.TAG = "GAME_SHORT_CUT";
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_SHORT_CUT;
    }

    public final int getDialogDays() {
        Config r0 = this.config;
        if (r0 != null) goto L7;
        return 3;
    L7:
        return r0.getDialogDays();
    }

    @Nullable
    public final Condition getGameCondition(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "gid");
        Config r0 = this.config;
        if (r0 == null) goto L36;
        List<Condition> r1 = r0.getCondition();
        if (r1 == null) goto L37;
        Iterator<Condition> r2 = r1.iterator();
        Condition r3 = null;
    L8:
        if (r2.hasNext() == false) goto L15;
        Condition r4 = r2.next();
        if (p1.n("default", r4.getGid()) == true) goto L11;
        if (Intrinsics.c(r7, r4.getGid()) == false) goto L8;
    L16:
        if (r4 == null) goto L19;
        r3 = r4;
    L19:
        boolean r8 = true;
        if (r3 != null) goto L22;
    L24:
        r8 = false;
    L25:
        if (r8 == false) goto L28;
        return null;
    L28:
        return r3;
    L22:
        if (r3.getDisable() != true) goto L24;
    L11:
        r3 = r4;
        goto L8
    L15:
        r4 = null;
        goto L16
    L37:
        return null;
    L36:
        return null;
    }

    @Nullable
    public final Text getGameText(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "lang");
        Config r0 = this.config;
        Text r1 = null;
        if (r0 == null) goto L23;
        List<Text> r2 = r0.getText();
        if (r2 == null) goto L24;
        Iterator<Text> r3 = r2.iterator();
        Text r4 = null;
    L8:
        if (r3.hasNext() == false) goto L15;
        Text r5 = r3.next();
        if (p1.n(Locale.ENGLISH.getLanguage(), r5.getLang()) == false) goto L13;
        r4 = r5;
    L13:
        if (p1.n(r7, r5.getLang()) == false) goto L8;
        r1 = r5;
        goto L8
    L15:
        if (r1 == null) goto L17;
        return r1;
    L17:
        return r4;
    L24:
        return null;
    L23:
        return null;
    }

    public final long getTipDelay() {
        Config r0 = this.config;
        if (r0 != null) goto L7;
        return 3000;
    L7:
        return r0.getTipDelay();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (p1.G(r4) == false) goto L11;
        this.config = (Config) com.yy.base.utils.json.a.j(r4, Config.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        m.c(this.TAG, "parse config error: %s", e, new Object[0]);
        return;
    }
}
