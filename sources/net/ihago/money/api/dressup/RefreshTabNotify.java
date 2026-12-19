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
public final class RefreshTabNotify extends AndroidMessage<RefreshTabNotify, Builder> {
    public static final ProtoAdapter<RefreshTabNotify> ADAPTER = null;
    public static final Parcelable.Creator<RefreshTabNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> categories;

    public static final class Builder extends Message.Builder<RefreshTabNotify, Builder> {
        public List<Integer> categories;

        public Builder() {
            this.categories = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RefreshTabNotify build() {
            return new RefreshTabNotify(this.categories, super.buildUnknownFields());
        }

        public Builder categories(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.categories = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RefreshTabNotify> r0 = ProtoAdapter.newMessageAdapter(RefreshTabNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RefreshTabNotify(List<Integer> r2) {
        this(r2, ByteString.EMPTY);
    }

    public RefreshTabNotify(List<Integer> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.categories = Internal.immutableCopyOf("categories", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RefreshTabNotify) == true) goto L8;
        return false;
    L8:
        RefreshTabNotify r6 = (RefreshTabNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.categories.equals(r6.categories) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.categories.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.categories = Internal.copyOf(this.categories);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
