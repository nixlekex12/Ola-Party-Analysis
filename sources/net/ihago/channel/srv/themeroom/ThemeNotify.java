package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeNotify extends AndroidMessage<ThemeNotify, Builder> {
    public static final ProtoAdapter<ThemeNotify> ADAPTER = null;
    public static final Parcelable.Creator<ThemeNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ActiveCoThemeTask#ADAPTER", tag = 51)
    public final ActiveCoThemeTask active_co_theme_task;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.CoThemeTaskFailed#ADAPTER", tag = 58)
    public final CoThemeTaskFailed active_co_theme_task_failed;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ApplyOpenNewTheme#ADAPTER", tag = 61)
    public final ApplyOpenNewTheme apply_open_new_theme;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ChangeThemeOwner#ADAPTER", tag = 15)
    public final ChangeThemeOwner change_theme_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.CloseTheme#ADAPTER", tag = 13)
    public final CloseTheme close_theme;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.OpenTheme#ADAPTER", tag = 10)
    public final OpenTheme enable_theme;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.NearlyClosed#ADAPTER", tag = 14)
    public final NearlyClosed nearly_closed;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.UpgradeCoThemeTask#ADAPTER", tag = 55)
    public final UpgradeCoThemeTask up_grade_co_theme_task;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.UpgradeProgress#ADAPTER", tag = 11)
    public final UpgradeProgress upgrade_progress;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.UpgradeSuccess#ADAPTER", tag = 12)
    public final UpgradeSuccess upgrade_success;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<ThemeNotify, Builder> {
        public ActiveCoThemeTask active_co_theme_task;
        public CoThemeTaskFailed active_co_theme_task_failed;
        public ApplyOpenNewTheme apply_open_new_theme;
        public ChangeThemeOwner change_theme_owner;
        public String cid;
        public CloseTheme close_theme;
        public OpenTheme enable_theme;
        public Header header;
        public NearlyClosed nearly_closed;
        public UpgradeCoThemeTask up_grade_co_theme_task;
        public UpgradeProgress upgrade_progress;
        public UpgradeSuccess upgrade_success;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        public Builder active_co_theme_task(ActiveCoThemeTask r1) {
            this.active_co_theme_task = r1;
            return this;
        }

        public Builder active_co_theme_task_failed(CoThemeTaskFailed r1) {
            this.active_co_theme_task_failed = r1;
            return this;
        }

        public Builder apply_open_new_theme(ApplyOpenNewTheme r1) {
            this.apply_open_new_theme = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeNotify build() {
            return new ThemeNotify(this.header, this.uris, this.cid, this.enable_theme, this.upgrade_progress, this.upgrade_success, this.close_theme, this.nearly_closed, this.change_theme_owner, this.active_co_theme_task, this.up_grade_co_theme_task, this.active_co_theme_task_failed, this.apply_open_new_theme, super.buildUnknownFields());
        }

        public Builder change_theme_owner(ChangeThemeOwner r1) {
            this.change_theme_owner = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder close_theme(CloseTheme r1) {
            this.close_theme = r1;
            return this;
        }

        public Builder enable_theme(OpenTheme r1) {
            this.enable_theme = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder nearly_closed(NearlyClosed r1) {
            this.nearly_closed = r1;
            return this;
        }

        public Builder up_grade_co_theme_task(UpgradeCoThemeTask r1) {
            this.up_grade_co_theme_task = r1;
            return this;
        }

        public Builder upgrade_progress(UpgradeProgress r1) {
            this.upgrade_progress = r1;
            return this;
        }

        public Builder upgrade_success(UpgradeSuccess r1) {
            this.upgrade_success = r1;
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeNotify> r0 = ProtoAdapter.newMessageAdapter(ThemeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ThemeNotify(Header r16, List<Integer> r17, String r18, OpenTheme r19, UpgradeProgress r20, UpgradeSuccess r21, CloseTheme r22, NearlyClosed r23, ChangeThemeOwner r24, ActiveCoThemeTask r25, UpgradeCoThemeTask r26, CoThemeTaskFailed r27, ApplyOpenNewTheme r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public ThemeNotify(Header r2, List<Integer> r3, String r4, OpenTheme r5, UpgradeProgress r6, UpgradeSuccess r7, CloseTheme r8, NearlyClosed r9, ChangeThemeOwner r10, ActiveCoThemeTask r11, UpgradeCoThemeTask r12, CoThemeTaskFailed r13, ApplyOpenNewTheme r14, ByteString r15) {
        super(ADAPTER, r15);
        this.header = r2;
        this.uris = Internal.immutableCopyOf("uris", r3);
        this.cid = r4;
        this.enable_theme = r5;
        this.upgrade_progress = r6;
        this.upgrade_success = r7;
        this.close_theme = r8;
        this.nearly_closed = r9;
        this.change_theme_owner = r10;
        this.active_co_theme_task = r11;
        this.up_grade_co_theme_task = r12;
        this.active_co_theme_task_failed = r13;
        this.apply_open_new_theme = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeNotify) == true) goto L8;
        return false;
    L8:
        ThemeNotify r6 = (ThemeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L37;
        if (this.uris.equals(r6.uris) == false) goto L37;
        if (Internal.equals(this.cid, r6.cid) == false) goto L37;
        if (Internal.equals(this.enable_theme, r6.enable_theme) == false) goto L37;
        if (Internal.equals(this.upgrade_progress, r6.upgrade_progress) == false) goto L37;
        if (Internal.equals(this.upgrade_success, r6.upgrade_success) == false) goto L37;
        if (Internal.equals(this.close_theme, r6.close_theme) == false) goto L37;
        if (Internal.equals(this.nearly_closed, r6.nearly_closed) == false) goto L37;
        if (Internal.equals(this.change_theme_owner, r6.change_theme_owner) == false) goto L37;
        if (Internal.equals(this.active_co_theme_task, r6.active_co_theme_task) == false) goto L37;
        if (Internal.equals(this.up_grade_co_theme_task, r6.up_grade_co_theme_task) == false) goto L37;
        if (Internal.equals(this.active_co_theme_task_failed, r6.active_co_theme_task_failed) == false) goto L37;
        if (Internal.equals(this.apply_open_new_theme, r6.apply_open_new_theme) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uris.hashCode()) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        OpenTheme r9 = this.enable_theme;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UpgradeProgress r12 = this.upgrade_progress;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UpgradeSuccess r15 = this.upgrade_success;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        CloseTheme r18 = this.close_theme;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        NearlyClosed r21 = this.nearly_closed;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ChangeThemeOwner r24 = this.change_theme_owner;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ActiveCoThemeTask r27 = this.active_co_theme_task;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        UpgradeCoThemeTask r30 = this.up_grade_co_theme_task;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        CoThemeTaskFailed r33 = this.active_co_theme_task_failed;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        ApplyOpenNewTheme r36 = this.apply_open_new_theme;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uris = Internal.copyOf(this.uris);
        r0.cid = this.cid;
        r0.enable_theme = this.enable_theme;
        r0.upgrade_progress = this.upgrade_progress;
        r0.upgrade_success = this.upgrade_success;
        r0.close_theme = this.close_theme;
        r0.nearly_closed = this.nearly_closed;
        r0.change_theme_owner = this.change_theme_owner;
        r0.active_co_theme_task = this.active_co_theme_task;
        r0.up_grade_co_theme_task = this.up_grade_co_theme_task;
        r0.active_co_theme_task_failed = this.active_co_theme_task_failed;
        r0.apply_open_new_theme = this.apply_open_new_theme;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
