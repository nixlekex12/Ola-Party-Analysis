package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LiveStatInfo extends AndroidMessage<LiveStatInfo, Builder> {
    public static final ProtoAdapter<LiveStatInfo> ADAPTER = null;
    public static final Parcelable.Creator<LiveStatInfo> CREATOR = null;
    public static final Long DEFAULT_BEGIN_LIVE_TIME = null;
    public static final Long DEFAULT_END_LIVE_TIME = null;
    public static final Long DEFAULT_RADIO_AUDIO_BEANS = null;
    public static final Long DEFAULT_RADIO_TOTAL_BEANS = null;
    public static final Long DEFAULT_RADIO_VIDEO_BEANS = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_SHOW_CHARM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long begin_live_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long end_live_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long radio_audio_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long radio_total_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long radio_video_beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long show_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<LiveStatInfo, Builder> {
        public long begin_live_time;
        public long end_live_time;
        public long radio_audio_beans;
        public long radio_total_beans;
        public long radio_video_beans;
        public String room_id;
        public long show_charm;
        public long uid;

        public Builder() {
        }

        public Builder begin_live_time(Long r3) {
            this.begin_live_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LiveStatInfo build() {
            return new LiveStatInfo(this.room_id, Long.valueOf(this.uid), Long.valueOf(this.radio_total_beans), Long.valueOf(this.radio_audio_beans), Long.valueOf(this.radio_video_beans), Long.valueOf(this.begin_live_time), Long.valueOf(this.end_live_time), Long.valueOf(this.show_charm), super.buildUnknownFields());
        }

        public Builder end_live_time(Long r3) {
            this.end_live_time = r3.longValue();
            return this;
        }

        public Builder radio_audio_beans(Long r3) {
            this.radio_audio_beans = r3.longValue();
            return this;
        }

        public Builder radio_total_beans(Long r3) {
            this.radio_total_beans = r3.longValue();
            return this;
        }

        public Builder radio_video_beans(Long r3) {
            this.radio_video_beans = r3.longValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder show_charm(Long r3) {
            this.show_charm = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LiveStatInfo> r0 = ProtoAdapter.newMessageAdapter(LiveStatInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_RADIO_TOTAL_BEANS = 0L;
        DEFAULT_RADIO_AUDIO_BEANS = 0L;
        DEFAULT_RADIO_VIDEO_BEANS = 0L;
        DEFAULT_BEGIN_LIVE_TIME = 0L;
        DEFAULT_END_LIVE_TIME = 0L;
        DEFAULT_SHOW_CHARM = 0L;
    }

    public LiveStatInfo(String r11, Long r12, Long r13, Long r14, Long r15, Long r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public LiveStatInfo(String r2, Long r3, Long r4, Long r5, Long r6, Long r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.room_id = r2;
        this.uid = r3;
        this.radio_total_beans = r4;
        this.radio_audio_beans = r5;
        this.radio_video_beans = r6;
        this.begin_live_time = r7;
        this.end_live_time = r8;
        this.show_charm = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LiveStatInfo) == true) goto L8;
        return false;
    L8:
        LiveStatInfo r6 = (LiveStatInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L27;
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.radio_total_beans, r6.radio_total_beans) == false) goto L27;
        if (Internal.equals(this.radio_audio_beans, r6.radio_audio_beans) == false) goto L27;
        if (Internal.equals(this.radio_video_beans, r6.radio_video_beans) == false) goto L27;
        if (Internal.equals(this.begin_live_time, r6.begin_live_time) == false) goto L27;
        if (Internal.equals(this.end_live_time, r6.end_live_time) == false) goto L27;
        if (Internal.equals(this.show_charm, r6.show_charm) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.radio_total_beans;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.radio_audio_beans;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.radio_video_beans;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.begin_live_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.end_live_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.show_charm;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.room_id = this.room_id;
        r0.uid = this.uid.longValue();
        r0.radio_total_beans = this.radio_total_beans.longValue();
        r0.radio_audio_beans = this.radio_audio_beans.longValue();
        r0.radio_video_beans = this.radio_video_beans.longValue();
        r0.begin_live_time = this.begin_live_time.longValue();
        r0.end_live_time = this.end_live_time.longValue();
        r0.show_charm = this.show_charm.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
