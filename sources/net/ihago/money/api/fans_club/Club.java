package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Club extends AndroidMessage<Club, Builder> {
    public static final ProtoAdapter<Club> ADAPTER = null;
    public static final Parcelable.Creator<Club> CREATOR = null;
    public static final Long DEFAULT_FANS_COUNT = null;
    public static final Long DEFAULT_INTIMACY = null;
    public static final String DEFAULT_LIVING_CID = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.Anchor#ADAPTER", tag = 1)
    public final Anchor anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 4)
    public final Long fans_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long intimacy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String living_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    public static final class Builder extends Message.Builder<Club, Builder> {
        public Anchor anchor;
        public long fans_count;
        public long intimacy;
        public String living_cid;
        public String name;

        public Builder() {
        }

        public Builder anchor(Anchor r1) {
            this.anchor = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Club build() {
            return new Club(this.anchor, this.name, Long.valueOf(this.intimacy), Long.valueOf(this.fans_count), this.living_cid, super.buildUnknownFields());
        }

        public Builder fans_count(Long r3) {
            this.fans_count = r3.longValue();
            return this;
        }

        public Builder intimacy(Long r3) {
            this.intimacy = r3.longValue();
            return this;
        }

        public Builder living_cid(String r1) {
            this.living_cid = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Club> r0 = ProtoAdapter.newMessageAdapter(Club.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INTIMACY = 0L;
        DEFAULT_FANS_COUNT = 0L;
    }

    public Club(Anchor r8, String r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Club(Anchor r2, String r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.anchor = r2;
        this.name = r3;
        this.intimacy = r4;
        this.fans_count = r5;
        this.living_cid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Club) == true) goto L8;
        return false;
    L8:
        Club r6 = (Club) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.anchor, r6.anchor) == false) goto L21;
        if (Internal.equals(this.name, r6.name) == false) goto L21;
        if (Internal.equals(this.intimacy, r6.intimacy) == false) goto L21;
        if (Internal.equals(this.fans_count, r6.fans_count) == false) goto L21;
        if (Internal.equals(this.living_cid, r6.living_cid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Anchor r2 = this.anchor;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.intimacy;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.fans_count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.living_cid;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.anchor = this.anchor;
        r0.name = this.name;
        r0.intimacy = this.intimacy.longValue();
        r0.fans_count = this.fans_count.longValue();
        r0.living_cid = this.living_cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
