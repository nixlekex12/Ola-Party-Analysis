package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BizPush extends AndroidMessage<BizPush, Builder> {
    public static final ProtoAdapter<BizPush> ADAPTER = null;
    public static final Parcelable.Creator<BizPush> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.ktv.api.biz.AddSongNotify#ADAPTER", tag = 11)
    public final AddSongNotify add_song_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.AudioPositionNotify#ADAPTER", tag = 17)
    public final AudioPositionNotify audio_position_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.BroadcastTransmissionNotify#ADAPTER", tag = 18)
    public final BroadcastTransmissionNotify broadcast_transmission_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.DelSongNotify#ADAPTER", tag = 13)
    public final DelSongNotify del_song_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.DragSortNotify#ADAPTER", tag = 20)
    public final DragSortNotify drag_sort_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.ktv.api.biz.PauseSongNotify#ADAPTER", tag = 15)
    public final PauseSongNotify pause_song_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.SongSetTopNotify#ADAPTER", tag = 12)
    public final SongSetTopNotify song_set_top_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.StartSingNotify#ADAPTER", tag = 14)
    public final StartSingNotify start_sing_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.SwitchAVModeNotify#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final SwitchAVModeNotify switch_av_mode_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.TerminateSongNotify#ADAPTER", tag = 16)
    public final TerminateSongNotify terminate_song_notify;

    @WireField(adapter = "net.ihago.ktv.api.biz.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<BizPush, Builder> {
        private int _uri_value;
        public AddSongNotify add_song_notify;
        public AudioPositionNotify audio_position_notify;
        public BroadcastTransmissionNotify broadcast_transmission_notify;
        public DelSongNotify del_song_notify;
        public DragSortNotify drag_sort_notify;
        public Header header;
        public PauseSongNotify pause_song_notify;
        public SongSetTopNotify song_set_top_notify;
        public StartSingNotify start_sing_notify;
        public SwitchAVModeNotify switch_av_mode_notify;
        public TerminateSongNotify terminate_song_notify;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder add_song_notify(AddSongNotify r1) {
            this.add_song_notify = r1;
            return this;
        }

        public Builder audio_position_notify(AudioPositionNotify r1) {
            this.audio_position_notify = r1;
            return this;
        }

        public Builder broadcast_transmission_notify(BroadcastTransmissionNotify r1) {
            this.broadcast_transmission_notify = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BizPush build() {
            return new BizPush(this.header, this.uri, this._uri_value, this.add_song_notify, this.song_set_top_notify, this.del_song_notify, this.start_sing_notify, this.pause_song_notify, this.terminate_song_notify, this.audio_position_notify, this.broadcast_transmission_notify, this.switch_av_mode_notify, this.drag_sort_notify, super.buildUnknownFields());
        }

        public Builder del_song_notify(DelSongNotify r1) {
            this.del_song_notify = r1;
            return this;
        }

        public Builder drag_sort_notify(DragSortNotify r1) {
            this.drag_sort_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder pause_song_notify(PauseSongNotify r1) {
            this.pause_song_notify = r1;
            return this;
        }

        public Builder song_set_top_notify(SongSetTopNotify r1) {
            this.song_set_top_notify = r1;
            return this;
        }

        public Builder start_sing_notify(StartSingNotify r1) {
            this.start_sing_notify = r1;
            return this;
        }

        public Builder switch_av_mode_notify(SwitchAVModeNotify r1) {
            this.switch_av_mode_notify = r1;
            return this;
        }

        public Builder terminate_song_notify(TerminateSongNotify r1) {
            this.terminate_song_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<BizPush> r0 = ProtoAdapter.newMessageAdapter(BizPush.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNotUse;
    }

    public BizPush(Header r16, Uri r17, int r18, AddSongNotify r19, SongSetTopNotify r20, DelSongNotify r21, StartSingNotify r22, PauseSongNotify r23, TerminateSongNotify r24, AudioPositionNotify r25, BroadcastTransmissionNotify r26, SwitchAVModeNotify r27, DragSortNotify r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public BizPush(Header r2, Uri r3, int r4, AddSongNotify r5, SongSetTopNotify r6, DelSongNotify r7, StartSingNotify r8, PauseSongNotify r9, TerminateSongNotify r10, AudioPositionNotify r11, BroadcastTransmissionNotify r12, SwitchAVModeNotify r13, DragSortNotify r14, ByteString r15) {
        super(ADAPTER, r15);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.add_song_notify = r5;
        this.song_set_top_notify = r6;
        this.del_song_notify = r7;
        this.start_sing_notify = r8;
        this.pause_song_notify = r9;
        this.terminate_song_notify = r10;
        this.audio_position_notify = r11;
        this.broadcast_transmission_notify = r12;
        this.switch_av_mode_notify = r13;
        this.drag_sort_notify = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BizPush) == true) goto L8;
        return false;
    L8:
        BizPush r6 = (BizPush) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L37;
        if (Internal.equals(this.uri, r6.uri) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L37;
        if (Internal.equals(this.add_song_notify, r6.add_song_notify) == false) goto L37;
        if (Internal.equals(this.song_set_top_notify, r6.song_set_top_notify) == false) goto L37;
        if (Internal.equals(this.del_song_notify, r6.del_song_notify) == false) goto L37;
        if (Internal.equals(this.start_sing_notify, r6.start_sing_notify) == false) goto L37;
        if (Internal.equals(this.pause_song_notify, r6.pause_song_notify) == false) goto L37;
        if (Internal.equals(this.terminate_song_notify, r6.terminate_song_notify) == false) goto L37;
        if (Internal.equals(this.audio_position_notify, r6.audio_position_notify) == false) goto L37;
        if (Internal.equals(this.broadcast_transmission_notify, r6.broadcast_transmission_notify) == false) goto L37;
        if (Internal.equals(this.switch_av_mode_notify, r6.switch_av_mode_notify) == false) goto L37;
        if (Internal.equals(this.drag_sort_notify, r6.drag_sort_notify) == false) goto L37;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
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
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        AddSongNotify r9 = this.add_song_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SongSetTopNotify r12 = this.song_set_top_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        DelSongNotify r15 = this.del_song_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        StartSingNotify r18 = this.start_sing_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PauseSongNotify r21 = this.pause_song_notify;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        TerminateSongNotify r24 = this.terminate_song_notify;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        AudioPositionNotify r27 = this.audio_position_notify;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        BroadcastTransmissionNotify r30 = this.broadcast_transmission_notify;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        SwitchAVModeNotify r33 = this.switch_av_mode_notify;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        DragSortNotify r36 = this.drag_sort_notify;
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.add_song_notify = this.add_song_notify;
        r0.song_set_top_notify = this.song_set_top_notify;
        r0.del_song_notify = this.del_song_notify;
        r0.start_sing_notify = this.start_sing_notify;
        r0.pause_song_notify = this.pause_song_notify;
        r0.terminate_song_notify = this.terminate_song_notify;
        r0.audio_position_notify = this.audio_position_notify;
        r0.broadcast_transmission_notify = this.broadcast_transmission_notify;
        r0.switch_av_mode_notify = this.switch_av_mode_notify;
        r0.drag_sort_notify = this.drag_sort_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
