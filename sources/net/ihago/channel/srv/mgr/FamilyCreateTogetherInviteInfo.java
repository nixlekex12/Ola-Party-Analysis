package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyCreateTogetherInviteInfo extends AndroidMessage<FamilyCreateTogetherInviteInfo, Builder> {
    public static final ProtoAdapter<FamilyCreateTogetherInviteInfo> ADAPTER = null;
    public static final Parcelable.Creator<FamilyCreateTogetherInviteInfo> CREATOR = null;
    public static final Long DEFAULT_INVITED_COUNT = null;
    public static final Long DEFAULT_INVITED_COUNT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Map<Long, Integer> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long invited_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long invited_count_limit;

    public static final class Builder extends Message.Builder<FamilyCreateTogetherInviteInfo, Builder> {
        public Map<Long, Integer> info;
        public long invited_count;
        public long invited_count_limit;

        public Builder() {
            this.info = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyCreateTogetherInviteInfo build() {
            return new FamilyCreateTogetherInviteInfo(Long.valueOf(this.invited_count_limit), Long.valueOf(this.invited_count), this.info, super.buildUnknownFields());
        }

        public Builder info(Map<Long, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }

        public Builder invited_count(Long r3) {
            this.invited_count = r3.longValue();
            return this;
        }

        public Builder invited_count_limit(Long r3) {
            this.invited_count_limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyCreateTogetherInviteInfo> r0 = ProtoAdapter.newMessageAdapter(FamilyCreateTogetherInviteInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITED_COUNT_LIMIT = 0L;
        DEFAULT_INVITED_COUNT = 0L;
    }

    public FamilyCreateTogetherInviteInfo(Long r2, Long r3, Map<Long, Integer> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FamilyCreateTogetherInviteInfo(Long r2, Long r3, Map<Long, Integer> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.invited_count_limit = r2;
        this.invited_count = r3;
        this.info = Internal.immutableCopyOf("info", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyCreateTogetherInviteInfo) == true) goto L8;
        return false;
    L8:
        FamilyCreateTogetherInviteInfo r6 = (FamilyCreateTogetherInviteInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.invited_count_limit, r6.invited_count_limit) == false) goto L17;
        if (Internal.equals(this.invited_count, r6.invited_count) == false) goto L17;
        if (this.info.equals(r6.info) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.invited_count_limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.invited_count;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.info.hashCode();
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
        r0.invited_count_limit = this.invited_count_limit.longValue();
        r0.invited_count = this.invited_count.longValue();
        r0.info = Internal.copyOf(this.info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
