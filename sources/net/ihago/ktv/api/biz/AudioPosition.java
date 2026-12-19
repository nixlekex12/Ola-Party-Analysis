package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AudioPosition extends AndroidMessage<AudioPosition, Builder> {
    public static final ProtoAdapter<AudioPosition> ADAPTER = null;
    public static final Parcelable.Creator<AudioPosition> CREATOR = null;
    public static final Long DEFAULT_AUDIO_TS = null;
    public static final Integer DEFAULT_POSITION = null;
    public static final String DEFAULT_SONG_ID = "";
    public static final Integer DEFAULT_TOTAL_DURATION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
    public final Long audio_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 3)
    public final Integer position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 4)
    public final Integer total_duration;

    public static final class Builder extends Message.Builder<AudioPosition, Builder> {
        public long audio_ts;
        public int position;
        public String song_id;
        public int total_duration;

        public Builder() {
        }

        public Builder audio_ts(Long r3) {
            this.audio_ts = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AudioPosition build() {
            return new AudioPosition(this.song_id, Long.valueOf(this.audio_ts), Integer.valueOf(this.position), Integer.valueOf(this.total_duration), super.buildUnknownFields());
        }

        public Builder position(Integer r1) {
            this.position = r1.intValue();
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder total_duration(Integer r1) {
            this.total_duration = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AudioPosition> r0 = ProtoAdapter.newMessageAdapter(AudioPosition.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AUDIO_TS = 0L;
        DEFAULT_POSITION = 0;
        DEFAULT_TOTAL_DURATION = 0;
    }

    public AudioPosition(String r7, Long r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AudioPosition(String r2, Long r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.song_id = r2;
        this.audio_ts = r3;
        this.position = r4;
        this.total_duration = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AudioPosition) == true) goto L8;
        return false;
    L8:
        AudioPosition r6 = (AudioPosition) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L19;
        if (Internal.equals(this.audio_ts, r6.audio_ts) == false) goto L19;
        if (Internal.equals(this.position, r6.position) == false) goto L19;
        if (Internal.equals(this.total_duration, r6.total_duration) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.song_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.audio_ts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.position;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.total_duration;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.song_id = this.song_id;
        r0.audio_ts = this.audio_ts.longValue();
        r0.position = this.position.intValue();
        r0.total_duration = this.total_duration.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
