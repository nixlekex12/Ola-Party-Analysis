package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Fans extends AndroidMessage<Fans, Builder> {
    public static final ProtoAdapter<Fans> ADAPTER = null;
    public static final Parcelable.Creator<Fans> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_INTIMACY = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_RANKING = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String avatar;

    @WireField(adapter = "net.ihago.money.api.fans_club.Badge#ADAPTER", tag = 4)
    public final Badge badge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long intimacy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 6)
    public final Long ranking;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<Fans, Builder> {
        public String avatar;
        public Badge badge;
        public long intimacy;
        public String name;
        public long ranking;
        public long uid;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder badge(Badge r1) {
            this.badge = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Fans build() {
            return new Fans(Long.valueOf(this.uid), this.avatar, this.name, this.badge, Long.valueOf(this.intimacy), Long.valueOf(this.ranking), super.buildUnknownFields());
        }

        public Builder intimacy(Long r3) {
            this.intimacy = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder ranking(Long r3) {
            this.ranking = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Fans> r0 = ProtoAdapter.newMessageAdapter(Fans.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_INTIMACY = 0L;
        DEFAULT_RANKING = 0L;
    }

    public Fans(Long r9, String r10, String r11, Badge r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Fans(Long r2, String r3, String r4, Badge r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.avatar = r3;
        this.name = r4;
        this.badge = r5;
        this.intimacy = r6;
        this.ranking = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Fans) == true) goto L8;
        return false;
    L8:
        Fans r6 = (Fans) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.badge, r6.badge) == false) goto L23;
        if (Internal.equals(this.intimacy, r6.intimacy) == false) goto L23;
        if (Internal.equals(this.ranking, r6.ranking) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Badge r12 = this.badge;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.intimacy;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.ranking;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.avatar = this.avatar;
        r0.name = this.name;
        r0.badge = this.badge;
        r0.intimacy = this.intimacy.longValue();
        r0.ranking = this.ranking.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
