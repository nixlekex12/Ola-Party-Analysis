package ikxd.informAgainst;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class InformAgainst extends AndroidMessage<InformAgainst, Builder> {
    public static final ProtoAdapter<InformAgainst> ADAPTER = null;
    public static final Parcelable.Creator<InformAgainst> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.informAgainst.AudioAIPornNotify#ADAPTER", tag = 16)
    public final AudioAIPornNotify audio_ai_porn_notify;

    @WireField(adapter = "ikxd.informAgainst.BannedNotify#ADAPTER", tag = 10)
    public final BannedNotify banned_notify;

    @WireField(adapter = "ikxd.informAgainst.FeedbackDoneReq#ADAPTER", tag = 12)
    public final FeedbackDoneReq feedback_done_req;

    @WireField(adapter = "ikxd.informAgainst.FeedbackDoneRes#ADAPTER", tag = 13)
    public final FeedbackDoneRes feedback_done_res;

    @WireField(adapter = "ikxd.informAgainst.FeedbackNotify#ADAPTER", tag = 11)
    public final FeedbackNotify feedback_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.informAgainst.ReportPKAudioNotify#ADAPTER", tag = 15)
    public final ReportPKAudioNotify report_pk_audio;

    @WireField(adapter = "ikxd.informAgainst.RoomDynamicPunishNotify#ADAPTER", tag = 17)
    public final RoomDynamicPunishNotify room_dp_punish;

    @WireField(adapter = "ikxd.informAgainst.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "ikxd.informAgainst.VideoWarnNotify#ADAPTER", tag = 14)
    public final VideoWarnNotify video_warn_notify;

    public static final class Builder extends Message.Builder<InformAgainst, Builder> {
        private int _uri_value;
        public AudioAIPornNotify audio_ai_porn_notify;
        public BannedNotify banned_notify;
        public FeedbackDoneReq feedback_done_req;
        public FeedbackDoneRes feedback_done_res;
        public FeedbackNotify feedback_notify;
        public Header header;
        public ReportPKAudioNotify report_pk_audio;
        public RoomDynamicPunishNotify room_dp_punish;
        public Uri uri;
        public VideoWarnNotify video_warn_notify;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder audio_ai_porn_notify(AudioAIPornNotify r1) {
            this.audio_ai_porn_notify = r1;
            return this;
        }

        public Builder banned_notify(BannedNotify r1) {
            this.banned_notify = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InformAgainst build() {
            return new InformAgainst(this.header, this.uri, this._uri_value, this.banned_notify, this.feedback_notify, this.feedback_done_req, this.feedback_done_res, this.video_warn_notify, this.report_pk_audio, this.audio_ai_porn_notify, this.room_dp_punish, super.buildUnknownFields());
        }

        public Builder feedback_done_req(FeedbackDoneReq r1) {
            this.feedback_done_req = r1;
            return this;
        }

        public Builder feedback_done_res(FeedbackDoneRes r1) {
            this.feedback_done_res = r1;
            return this;
        }

        public Builder feedback_notify(FeedbackNotify r1) {
            this.feedback_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder report_pk_audio(ReportPKAudioNotify r1) {
            this.report_pk_audio = r1;
            return this;
        }

        public Builder room_dp_punish(RoomDynamicPunishNotify r1) {
            this.room_dp_punish = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder video_warn_notify(VideoWarnNotify r1) {
            this.video_warn_notify = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InformAgainst> r0 = ProtoAdapter.newMessageAdapter(InformAgainst.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public InformAgainst(Header r14, Uri r15, int r16, BannedNotify r17, FeedbackNotify r18, FeedbackDoneReq r19, FeedbackDoneRes r20, VideoWarnNotify r21, ReportPKAudioNotify r22, AudioAIPornNotify r23, RoomDynamicPunishNotify r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public InformAgainst(Header r2, Uri r3, int r4, BannedNotify r5, FeedbackNotify r6, FeedbackDoneReq r7, FeedbackDoneRes r8, VideoWarnNotify r9, ReportPKAudioNotify r10, AudioAIPornNotify r11, RoomDynamicPunishNotify r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.banned_notify = r5;
        this.feedback_notify = r6;
        this.feedback_done_req = r7;
        this.feedback_done_res = r8;
        this.video_warn_notify = r9;
        this.report_pk_audio = r10;
        this.audio_ai_porn_notify = r11;
        this.room_dp_punish = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InformAgainst) == true) goto L8;
        return false;
    L8:
        InformAgainst r6 = (InformAgainst) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L33;
        if (Internal.equals(this.banned_notify, r6.banned_notify) == false) goto L33;
        if (Internal.equals(this.feedback_notify, r6.feedback_notify) == false) goto L33;
        if (Internal.equals(this.feedback_done_req, r6.feedback_done_req) == false) goto L33;
        if (Internal.equals(this.feedback_done_res, r6.feedback_done_res) == false) goto L33;
        if (Internal.equals(this.video_warn_notify, r6.video_warn_notify) == false) goto L33;
        if (Internal.equals(this.report_pk_audio, r6.report_pk_audio) == false) goto L33;
        if (Internal.equals(this.audio_ai_porn_notify, r6.audio_ai_porn_notify) == false) goto L33;
        if (Internal.equals(this.room_dp_punish, r6.room_dp_punish) == false) goto L33;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        BannedNotify r9 = this.banned_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        FeedbackNotify r12 = this.feedback_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        FeedbackDoneReq r15 = this.feedback_done_req;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        FeedbackDoneRes r18 = this.feedback_done_res;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        VideoWarnNotify r21 = this.video_warn_notify;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ReportPKAudioNotify r24 = this.report_pk_audio;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        AudioAIPornNotify r27 = this.audio_ai_porn_notify;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        RoomDynamicPunishNotify r30 = this.room_dp_punish;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.banned_notify = this.banned_notify;
        r0.feedback_notify = this.feedback_notify;
        r0.feedback_done_req = this.feedback_done_req;
        r0.feedback_done_res = this.feedback_done_res;
        r0.video_warn_notify = this.video_warn_notify;
        r0.report_pk_audio = this.report_pk_audio;
        r0.audio_ai_porn_notify = this.audio_ai_porn_notify;
        r0.room_dp_punish = this.room_dp_punish;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
