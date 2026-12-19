package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SimpleReward extends AndroidMessage<SimpleReward, Builder> {
    public static final ProtoAdapter<SimpleReward> ADAPTER = null;
    public static final Parcelable.Creator<SimpleReward> CREATOR = null;
    public static final String DEFAULT_EMOJI_ID = "";
    public static final Long DEFAULT_REWARD_ID = null;
    public static final Long DEFAULT_REWARD_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String emoji_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long reward_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long reward_type;

    public static final class Builder extends Message.Builder<SimpleReward, Builder> {
        public String emoji_id;
        public long reward_id;
        public long reward_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SimpleReward build() {
            return new SimpleReward(Long.valueOf(this.reward_id), Long.valueOf(this.reward_type), this.emoji_id, super.buildUnknownFields());
        }

        public Builder emoji_id(String r1) {
            this.emoji_id = r1;
            return this;
        }

        public Builder reward_id(Long r3) {
            this.reward_id = r3.longValue();
            return this;
        }

        public Builder reward_type(Long r3) {
            this.reward_type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SimpleReward> r0 = ProtoAdapter.newMessageAdapter(SimpleReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REWARD_ID = 0L;
        DEFAULT_REWARD_TYPE = 0L;
    }

    public SimpleReward(Long r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SimpleReward(Long r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.reward_id = r2;
        this.reward_type = r3;
        this.emoji_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SimpleReward) == true) goto L8;
        return false;
    L8:
        SimpleReward r6 = (SimpleReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.reward_id, r6.reward_id) == false) goto L17;
        if (Internal.equals(this.reward_type, r6.reward_type) == false) goto L17;
        if (Internal.equals(this.emoji_id, r6.emoji_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.reward_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.reward_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.emoji_id;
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
        r0.reward_id = this.reward_id.longValue();
        r0.reward_type = this.reward_type.longValue();
        r0.emoji_id = this.emoji_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
