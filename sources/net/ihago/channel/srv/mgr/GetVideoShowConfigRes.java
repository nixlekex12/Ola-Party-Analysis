package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetVideoShowConfigRes extends AndroidMessage<GetVideoShowConfigRes, Builder> {
    public static final ProtoAdapter<GetVideoShowConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetVideoShowConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_ENABLE_KTV = null;
    public static final Boolean DEFAULT_ENABLE_MULTIVIDEO_KTV = null;
    public static final Boolean DEFAULT_LYRIC_PANEL_CLOSE_BUTTON = null;
    public static final Boolean DEFAULT_LYRIC_PANEL_MIN_BUTTON = null;
    public static final Boolean DEFAULT_PK_ENTRY = null;
    public static final Boolean DEFAULT_SCREENCAP_WHITELIST = null;
    public static final Boolean DEFAULT_VIDEO_PERMISSION = null;
    public static final Boolean DEFAULT_VIDEO_SING_BUTTON = null;
    public static final Boolean DEFAULT_VIDEO_SING_MODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean enable_ktv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean enable_multivideo_ktv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean lyric_panel_close_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean lyric_panel_min_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean pk_entry;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean screencap_whitelist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean video_permission;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean video_sing_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean video_sing_mode;

    public static final class Builder extends Message.Builder<GetVideoShowConfigRes, Builder> {
        public boolean enable_ktv;
        public boolean enable_multivideo_ktv;
        public boolean lyric_panel_close_button;
        public boolean lyric_panel_min_button;
        public boolean pk_entry;
        public Result result;
        public boolean screencap_whitelist;
        public boolean video_permission;
        public boolean video_sing_button;
        public boolean video_sing_mode;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetVideoShowConfigRes build() {
            return new GetVideoShowConfigRes(this.result, Boolean.valueOf(this.video_sing_button), Boolean.valueOf(this.video_permission), Boolean.valueOf(this.video_sing_mode), Boolean.valueOf(this.lyric_panel_close_button), Boolean.valueOf(this.lyric_panel_min_button), Boolean.valueOf(this.enable_ktv), Boolean.valueOf(this.pk_entry), Boolean.valueOf(this.screencap_whitelist), Boolean.valueOf(this.enable_multivideo_ktv), super.buildUnknownFields());
        }

        public Builder enable_ktv(Boolean r1) {
            this.enable_ktv = r1.booleanValue();
            return this;
        }

        public Builder enable_multivideo_ktv(Boolean r1) {
            this.enable_multivideo_ktv = r1.booleanValue();
            return this;
        }

        public Builder lyric_panel_close_button(Boolean r1) {
            this.lyric_panel_close_button = r1.booleanValue();
            return this;
        }

        public Builder lyric_panel_min_button(Boolean r1) {
            this.lyric_panel_min_button = r1.booleanValue();
            return this;
        }

        public Builder pk_entry(Boolean r1) {
            this.pk_entry = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder screencap_whitelist(Boolean r1) {
            this.screencap_whitelist = r1.booleanValue();
            return this;
        }

        public Builder video_permission(Boolean r1) {
            this.video_permission = r1.booleanValue();
            return this;
        }

        public Builder video_sing_button(Boolean r1) {
            this.video_sing_button = r1.booleanValue();
            return this;
        }

        public Builder video_sing_mode(Boolean r1) {
            this.video_sing_mode = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetVideoShowConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetVideoShowConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_VIDEO_SING_BUTTON = r1;
        DEFAULT_VIDEO_PERMISSION = r1;
        DEFAULT_VIDEO_SING_MODE = r1;
        DEFAULT_LYRIC_PANEL_CLOSE_BUTTON = r1;
        DEFAULT_LYRIC_PANEL_MIN_BUTTON = r1;
        DEFAULT_ENABLE_KTV = r1;
        DEFAULT_PK_ENTRY = r1;
        DEFAULT_SCREENCAP_WHITELIST = r1;
        DEFAULT_ENABLE_MULTIVIDEO_KTV = r1;
    }

    public GetVideoShowConfigRes(Result r13, Boolean r14, Boolean r15, Boolean r16, Boolean r17, Boolean r18, Boolean r19, Boolean r20, Boolean r21, Boolean r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetVideoShowConfigRes(Result r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, Boolean r7, Boolean r8, Boolean r9, Boolean r10, Boolean r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.video_sing_button = r3;
        this.video_permission = r4;
        this.video_sing_mode = r5;
        this.lyric_panel_close_button = r6;
        this.lyric_panel_min_button = r7;
        this.enable_ktv = r8;
        this.pk_entry = r9;
        this.screencap_whitelist = r10;
        this.enable_multivideo_ktv = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetVideoShowConfigRes) == true) goto L8;
        return false;
    L8:
        GetVideoShowConfigRes r6 = (GetVideoShowConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.video_sing_button, r6.video_sing_button) == false) goto L31;
        if (Internal.equals(this.video_permission, r6.video_permission) == false) goto L31;
        if (Internal.equals(this.video_sing_mode, r6.video_sing_mode) == false) goto L31;
        if (Internal.equals(this.lyric_panel_close_button, r6.lyric_panel_close_button) == false) goto L31;
        if (Internal.equals(this.lyric_panel_min_button, r6.lyric_panel_min_button) == false) goto L31;
        if (Internal.equals(this.enable_ktv, r6.enable_ktv) == false) goto L31;
        if (Internal.equals(this.pk_entry, r6.pk_entry) == false) goto L31;
        if (Internal.equals(this.screencap_whitelist, r6.screencap_whitelist) == false) goto L31;
        if (Internal.equals(this.enable_multivideo_ktv, r6.enable_multivideo_ktv) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.video_sing_button;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.video_permission;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.video_sing_mode;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.lyric_panel_close_button;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.lyric_panel_min_button;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.enable_ktv;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.pk_entry;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.screencap_whitelist;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.enable_multivideo_ktv;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.video_sing_button = this.video_sing_button.booleanValue();
        r0.video_permission = this.video_permission.booleanValue();
        r0.video_sing_mode = this.video_sing_mode.booleanValue();
        r0.lyric_panel_close_button = this.lyric_panel_close_button.booleanValue();
        r0.lyric_panel_min_button = this.lyric_panel_min_button.booleanValue();
        r0.enable_ktv = this.enable_ktv.booleanValue();
        r0.pk_entry = this.pk_entry.booleanValue();
        r0.screencap_whitelist = this.screencap_whitelist.booleanValue();
        r0.enable_multivideo_ktv = this.enable_multivideo_ktv.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
