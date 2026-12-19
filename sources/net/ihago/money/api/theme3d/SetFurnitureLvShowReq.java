package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetFurnitureLvShowReq extends AndroidMessage<SetFurnitureLvShowReq, Builder> {
    public static final ProtoAdapter<SetFurnitureLvShowReq> ADAPTER = null;
    public static final Parcelable.Creator<SetFurnitureLvShowReq> CREATOR = null;
    public static final Long DEFAULT_FUR_ID = null;
    public static final Integer DEFAULT_FUR_LV = null;
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long fur_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer fur_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String theme_id;

    public static final class Builder extends Message.Builder<SetFurnitureLvShowReq, Builder> {
        public long fur_id;
        public int fur_lv;
        public String theme_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetFurnitureLvShowReq build() {
            return new SetFurnitureLvShowReq(this.theme_id, Long.valueOf(this.fur_id), Integer.valueOf(this.fur_lv), super.buildUnknownFields());
        }

        public Builder fur_id(Long r3) {
            this.fur_id = r3.longValue();
            return this;
        }

        public Builder fur_lv(Integer r1) {
            this.fur_lv = r1.intValue();
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetFurnitureLvShowReq> r0 = ProtoAdapter.newMessageAdapter(SetFurnitureLvShowReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FUR_ID = 0L;
        DEFAULT_FUR_LV = 0;
    }

    public SetFurnitureLvShowReq(String r2, Long r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SetFurnitureLvShowReq(String r2, Long r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.theme_id = r2;
        this.fur_id = r3;
        this.fur_lv = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetFurnitureLvShowReq) == true) goto L8;
        return false;
    L8:
        SetFurnitureLvShowReq r6 = (SetFurnitureLvShowReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L17;
        if (Internal.equals(this.fur_id, r6.fur_id) == false) goto L17;
        if (Internal.equals(this.fur_lv, r6.fur_lv) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.fur_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.fur_lv;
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
        r0.theme_id = this.theme_id;
        r0.fur_id = this.fur_id.longValue();
        r0.fur_lv = this.fur_lv.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
