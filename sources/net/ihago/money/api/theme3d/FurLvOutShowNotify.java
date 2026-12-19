package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FurLvOutShowNotify extends AndroidMessage<FurLvOutShowNotify, Builder> {
    public static final ProtoAdapter<FurLvOutShowNotify> ADAPTER = null;
    public static final Parcelable.Creator<FurLvOutShowNotify> CREATOR = null;
    public static final Long DEFAULT_SCORE = null;
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.theme3d.FurnitureData#ADAPTER", tag = 1)
    public final FurnitureData info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String theme_id;

    public static final class Builder extends Message.Builder<FurLvOutShowNotify, Builder> {
        public FurnitureData info;
        public long score;
        public String theme_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FurLvOutShowNotify build() {
            return new FurLvOutShowNotify(this.info, Long.valueOf(this.score), this.theme_id, super.buildUnknownFields());
        }

        public Builder info(FurnitureData r1) {
            this.info = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FurLvOutShowNotify> r0 = ProtoAdapter.newMessageAdapter(FurLvOutShowNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
    }

    public FurLvOutShowNotify(FurnitureData r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FurLvOutShowNotify(FurnitureData r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.info = r2;
        this.score = r3;
        this.theme_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FurLvOutShowNotify) == true) goto L8;
        return false;
    L8:
        FurLvOutShowNotify r6 = (FurLvOutShowNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L17;
        if (Internal.equals(this.score, r6.score) == false) goto L17;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        FurnitureData r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.theme_id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.info = this.info;
        r0.score = this.score.longValue();
        r0.theme_id = this.theme_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
