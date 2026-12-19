package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemReservation extends AndroidMessage<ItemReservation, Builder> {
    public static final ProtoAdapter<ItemReservation> ADAPTER = null;
    public static final Parcelable.Creator<ItemReservation> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_RESERVED = null;
    public static final Long DEFAULT_RESTYPE = null;
    public static final String DEFAULT_RESURL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String Icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long ResType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String ResURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean Reserved;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameItemDynamic#ADAPTER", tag = 10)
    public final GameItemDynamic dynamic;

    public static final class Builder extends Message.Builder<ItemReservation, Builder> {
        public String Desc;
        public long ID;
        public String Icon;
        public long ResType;
        public String ResURL;
        public boolean Reserved;
        public GameItemDynamic dynamic;

        public Builder() {
        }

        public Builder Desc(String r1) {
            this.Desc = r1;
            return this;
        }

        public Builder ID(Long r3) {
            this.ID = r3.longValue();
            return this;
        }

        public Builder Icon(String r1) {
            this.Icon = r1;
            return this;
        }

        public Builder ResType(Long r3) {
            this.ResType = r3.longValue();
            return this;
        }

        public Builder ResURL(String r1) {
            this.ResURL = r1;
            return this;
        }

        public Builder Reserved(Boolean r1) {
            this.Reserved = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemReservation build() {
            return new ItemReservation(Long.valueOf(this.ID), this.Desc, Boolean.valueOf(this.Reserved), this.ResURL, Long.valueOf(this.ResType), this.Icon, this.dynamic, super.buildUnknownFields());
        }

        public Builder dynamic(GameItemDynamic r1) {
            this.dynamic = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ItemReservation> r0 = ProtoAdapter.newMessageAdapter(ItemReservation.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_RESERVED = Boolean.FALSE;
        DEFAULT_RESTYPE = 0L;
    }

    public ItemReservation(Long r10, String r11, Boolean r12, String r13, Long r14, String r15, GameItemDynamic r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ItemReservation(Long r2, String r3, Boolean r4, String r5, Long r6, String r7, GameItemDynamic r8, ByteString r9) {
        super(ADAPTER, r9);
        this.ID = r2;
        this.Desc = r3;
        this.Reserved = r4;
        this.ResURL = r5;
        this.ResType = r6;
        this.Icon = r7;
        this.dynamic = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemReservation) == true) goto L8;
        return false;
    L8:
        ItemReservation r6 = (ItemReservation) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L25;
        if (Internal.equals(this.Desc, r6.Desc) == false) goto L25;
        if (Internal.equals(this.Reserved, r6.Reserved) == false) goto L25;
        if (Internal.equals(this.ResURL, r6.ResURL) == false) goto L25;
        if (Internal.equals(this.ResType, r6.ResType) == false) goto L25;
        if (Internal.equals(this.Icon, r6.Icon) == false) goto L25;
        if (Internal.equals(this.dynamic, r6.dynamic) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Desc;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.Reserved;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.ResURL;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.ResType;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.Icon;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GameItemDynamic r21 = this.dynamic;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ID = this.ID.longValue();
        r0.Desc = this.Desc;
        r0.Reserved = this.Reserved.booleanValue();
        r0.ResURL = this.ResURL;
        r0.ResType = this.ResType.longValue();
        r0.Icon = this.Icon;
        r0.dynamic = this.dynamic;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
