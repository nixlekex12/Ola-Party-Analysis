package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MakeUpExtend extends AndroidMessage<MakeUpExtend, Builder> {
    public static final ProtoAdapter<MakeUpExtend> ADAPTER = null;
    public static final Parcelable.Creator<MakeUpExtend> CREATOR = null;
    public static final Long DEFAULT_ALL_COLOR_PALETTE_ID = null;
    public static final Long DEFAULT_REC_COLOR_PALETTE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long all_color_palette_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long rec_color_palette_id;

    public static final class Builder extends Message.Builder<MakeUpExtend, Builder> {
        public long all_color_palette_id;
        public long rec_color_palette_id;

        public Builder() {
        }

        public Builder all_color_palette_id(Long r3) {
            this.all_color_palette_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MakeUpExtend build() {
            return new MakeUpExtend(Long.valueOf(this.all_color_palette_id), Long.valueOf(this.rec_color_palette_id), super.buildUnknownFields());
        }

        public Builder rec_color_palette_id(Long r3) {
            this.rec_color_palette_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MakeUpExtend> r0 = ProtoAdapter.newMessageAdapter(MakeUpExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_COLOR_PALETTE_ID = 0L;
        DEFAULT_REC_COLOR_PALETTE_ID = 0L;
    }

    public MakeUpExtend(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MakeUpExtend(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.all_color_palette_id = r2;
        this.rec_color_palette_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MakeUpExtend) == true) goto L8;
        return false;
    L8:
        MakeUpExtend r6 = (MakeUpExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.all_color_palette_id, r6.all_color_palette_id) == false) goto L15;
        if (Internal.equals(this.rec_color_palette_id, r6.rec_color_palette_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.all_color_palette_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.rec_color_palette_id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.all_color_palette_id = this.all_color_palette_id.longValue();
        r0.rec_color_palette_id = this.rec_color_palette_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
