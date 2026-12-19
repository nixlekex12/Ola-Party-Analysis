package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SelectFriendNotify extends AndroidMessage<SelectFriendNotify, Builder> {
    public static final ProtoAdapter<SelectFriendNotify> ADAPTER = null;
    public static final Parcelable.Creator<SelectFriendNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.makefriend.SelectFriendItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SelectFriendItem> select_friend_items;

    public static final class Builder extends Message.Builder<SelectFriendNotify, Builder> {
        public List<SelectFriendItem> select_friend_items;

        public Builder() {
            this.select_friend_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SelectFriendNotify build() {
            return new SelectFriendNotify(this.select_friend_items, super.buildUnknownFields());
        }

        public Builder select_friend_items(List<SelectFriendItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.select_friend_items = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SelectFriendNotify> r0 = ProtoAdapter.newMessageAdapter(SelectFriendNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SelectFriendNotify(List<SelectFriendItem> r2) {
        this(r2, ByteString.EMPTY);
    }

    public SelectFriendNotify(List<SelectFriendItem> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.select_friend_items = Internal.immutableCopyOf("select_friend_items", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SelectFriendNotify) == true) goto L8;
        return false;
    L8:
        SelectFriendNotify r6 = (SelectFriendNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.select_friend_items.equals(r6.select_friend_items) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.select_friend_items.hashCode();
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
        r0.select_friend_items = Internal.copyOf(this.select_friend_items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
