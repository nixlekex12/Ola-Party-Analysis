package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChooseSongLibReq extends AndroidMessage<ChooseSongLibReq, Builder> {
    public static final ProtoAdapter<ChooseSongLibReq> ADAPTER = null;
    public static final Parcelable.Creator<ChooseSongLibReq> CREATOR = null;
    public static final Long DEFAULT_SONG_LIB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long song_lib_type;

    public static final class Builder extends Message.Builder<ChooseSongLibReq, Builder> {
        public long song_lib_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChooseSongLibReq build() {
            return new ChooseSongLibReq(Long.valueOf(this.song_lib_type), super.buildUnknownFields());
        }

        public Builder song_lib_type(Long r3) {
            this.song_lib_type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChooseSongLibReq> r0 = ProtoAdapter.newMessageAdapter(ChooseSongLibReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SONG_LIB_TYPE = 0L;
    }

    public ChooseSongLibReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public ChooseSongLibReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.song_lib_type = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChooseSongLibReq) == true) goto L8;
        return false;
    L8:
        ChooseSongLibReq r6 = (ChooseSongLibReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.song_lib_type, r6.song_lib_type) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.song_lib_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.song_lib_type = this.song_lib_type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
