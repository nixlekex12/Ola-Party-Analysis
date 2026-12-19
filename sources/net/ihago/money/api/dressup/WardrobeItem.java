package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WardrobeItem extends AndroidMessage<WardrobeItem, Builder> {
    public static final ProtoAdapter<WardrobeItem> ADAPTER = null;
    public static final Parcelable.Creator<WardrobeItem> CREATOR = null;
    public static final Long DEFAULT_BUY_TIMESTAMP = null;
    public static final Integer DEFAULT_CATEGORY = null;
    public static final Long DEFAULT_EXPIRE_AT = null;
    public static final Long DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long buy_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long expire_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = BuildConfig.VERSION_CODE)
    public final List<Integer> labels;

    public static final class Builder extends Message.Builder<WardrobeItem, Builder> {
        public long buy_timestamp;
        public int category;
        public long expire_at;
        public long id;
        public List<Integer> labels;

        public Builder() {
            this.labels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WardrobeItem build() {
            return new WardrobeItem(Long.valueOf(this.id), Integer.valueOf(this.category), Long.valueOf(this.buy_timestamp), Long.valueOf(this.expire_at), this.labels, super.buildUnknownFields());
        }

        public Builder buy_timestamp(Long r3) {
            this.buy_timestamp = r3.longValue();
            return this;
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder expire_at(Long r3) {
            this.expire_at = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder labels(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.labels = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WardrobeItem> r0 = ProtoAdapter.newMessageAdapter(WardrobeItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_CATEGORY = 0;
        DEFAULT_BUY_TIMESTAMP = 0L;
        DEFAULT_EXPIRE_AT = 0L;
    }

    public WardrobeItem(Long r8, Integer r9, Long r10, Long r11, List<Integer> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public WardrobeItem(Long r2, Integer r3, Long r4, Long r5, List<Integer> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.id = r2;
        this.category = r3;
        this.buy_timestamp = r4;
        this.expire_at = r5;
        this.labels = Internal.immutableCopyOf("labels", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WardrobeItem) == true) goto L8;
        return false;
    L8:
        WardrobeItem r6 = (WardrobeItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.category, r6.category) == false) goto L21;
        if (Internal.equals(this.buy_timestamp, r6.buy_timestamp) == false) goto L21;
        if (Internal.equals(this.expire_at, r6.expire_at) == false) goto L21;
        if (this.labels.equals(r6.labels) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.category;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.buy_timestamp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.expire_at;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.labels.hashCode();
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
        r0.id = this.id.longValue();
        r0.category = this.category.intValue();
        r0.buy_timestamp = this.buy_timestamp.longValue();
        r0.expire_at = this.expire_at.longValue();
        r0.labels = Internal.copyOf(this.labels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
