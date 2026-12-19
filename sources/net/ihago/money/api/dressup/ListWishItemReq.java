package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListWishItemReq extends AndroidMessage<ListWishItemReq, Builder> {
    public static final ProtoAdapter<ListWishItemReq> ADAPTER = null;
    public static final Parcelable.Creator<ListWishItemReq> CREATOR = null;
    public static final Long DEFAULT_LATEST = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> categories;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long latest;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ListWishItemReq, Builder> {
        public List<Integer> categories;
        public long latest;
        public long uid;

        public Builder() {
            this.categories = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListWishItemReq build() {
            return new ListWishItemReq(Long.valueOf(this.uid), this.categories, Long.valueOf(this.latest), super.buildUnknownFields());
        }

        public Builder categories(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.categories = r1;
            return this;
        }

        public Builder latest(Long r3) {
            this.latest = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ListWishItemReq> r0 = ProtoAdapter.newMessageAdapter(ListWishItemReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_LATEST = 0L;
    }

    public ListWishItemReq(Long r2, List<Integer> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListWishItemReq(Long r2, List<Integer> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.categories = Internal.immutableCopyOf("categories", r3);
        this.latest = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListWishItemReq) == true) goto L8;
        return false;
    L8:
        ListWishItemReq r6 = (ListWishItemReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (this.categories.equals(r6.categories) == false) goto L17;
        if (Internal.equals(this.latest, r6.latest) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.categories.hashCode()) * 37;
        Long r6 = this.latest;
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
        r0.uid = this.uid.longValue();
        r0.categories = Internal.copyOf(this.categories);
        r0.latest = this.latest.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
