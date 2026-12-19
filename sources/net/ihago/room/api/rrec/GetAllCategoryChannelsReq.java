package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAllCategoryChannelsReq extends AndroidMessage<GetAllCategoryChannelsReq, Builder> {
    public static final ProtoAdapter<GetAllCategoryChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetAllCategoryChannelsReq> CREATOR = null;
    public static final Boolean DEFAULT_CHANNEL_OWNER_WHITELIST = null;
    public static final Integer DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_LOCAL_REGION_ONLY = null;
    public static final Integer DEFAULT_OFFSET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean channel_owner_whitelist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean local_region_only;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer offset;

    public static final class Builder extends Message.Builder<GetAllCategoryChannelsReq, Builder> {
        public List<Integer> cat_id;
        public boolean channel_owner_whitelist;
        public int limit;
        public boolean local_region_only;
        public int offset;

        public Builder() {
            this.cat_id = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllCategoryChannelsReq build() {
            return new GetAllCategoryChannelsReq(this.cat_id, Boolean.valueOf(this.channel_owner_whitelist), Integer.valueOf(this.offset), Integer.valueOf(this.limit), Boolean.valueOf(this.local_region_only), super.buildUnknownFields());
        }

        public Builder cat_id(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.cat_id = r1;
            return this;
        }

        public Builder channel_owner_whitelist(Boolean r1) {
            this.channel_owner_whitelist = r1.booleanValue();
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder local_region_only(Boolean r1) {
            this.local_region_only = r1.booleanValue();
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetAllCategoryChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetAllCategoryChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_CHANNEL_OWNER_WHITELIST = r1;
        DEFAULT_OFFSET = 0;
        DEFAULT_LIMIT = 0;
        DEFAULT_LOCAL_REGION_ONLY = r1;
    }

    public GetAllCategoryChannelsReq(List<Integer> r8, Boolean r9, Integer r10, Integer r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetAllCategoryChannelsReq(List<Integer> r2, Boolean r3, Integer r4, Integer r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cat_id = Internal.immutableCopyOf("cat_id", r2);
        this.channel_owner_whitelist = r3;
        this.offset = r4;
        this.limit = r5;
        this.local_region_only = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllCategoryChannelsReq) == true) goto L8;
        return false;
    L8:
        GetAllCategoryChannelsReq r6 = (GetAllCategoryChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.cat_id.equals(r6.cat_id) == false) goto L21;
        if (Internal.equals(this.channel_owner_whitelist, r6.channel_owner_whitelist) == false) goto L21;
        if (Internal.equals(this.offset, r6.offset) == false) goto L21;
        if (Internal.equals(this.limit, r6.limit) == false) goto L21;
        if (Internal.equals(this.local_region_only, r6.local_region_only) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.cat_id.hashCode()) * 37;
        Boolean r2 = this.channel_owner_whitelist;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.local_region_only;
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
        r0.cat_id = Internal.copyOf(this.cat_id);
        r0.channel_owner_whitelist = this.channel_owner_whitelist.booleanValue();
        r0.offset = this.offset.intValue();
        r0.limit = this.limit.intValue();
        r0.local_region_only = this.local_region_only.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
