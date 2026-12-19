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
public final class CategoryChannel extends AndroidMessage<CategoryChannel, Builder> {
    public static final ProtoAdapter<CategoryChannel> ADAPTER = null;
    public static final Parcelable.Creator<CategoryChannel> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> channels;

    public static final class Builder extends Message.Builder<CategoryChannel, Builder> {
        public List<String> channels;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CategoryChannel build() {
            return new CategoryChannel(this.channels, super.buildUnknownFields());
        }

        public Builder channels(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CategoryChannel> r0 = ProtoAdapter.newMessageAdapter(CategoryChannel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CategoryChannel(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public CategoryChannel(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.channels = Internal.immutableCopyOf("channels", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CategoryChannel) == true) goto L8;
        return false;
    L8:
        CategoryChannel r6 = (CategoryChannel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.channels.equals(r6.channels) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.channels.hashCode();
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
        r0.channels = Internal.copyOf(this.channels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
