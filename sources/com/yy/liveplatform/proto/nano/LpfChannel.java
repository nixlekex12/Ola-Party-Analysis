package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.g;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfChannel {

    public static final class ChannelManageNoticeBoradcast extends h {
        private static volatile ChannelManageNoticeBoradcast[] _emptyArray;
        public boolean op;
        public int opera;
        public String reason;
        public long sid;
        public long[] uids;

        public ChannelManageNoticeBoradcast() {
            clear();
        }

        public static ChannelManageNoticeBoradcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChannelManageNoticeBoradcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChannelManageNoticeBoradcast parseFrom(a r1) throws IOException {
            return new ChannelManageNoticeBoradcast().mergeFrom(r1);
        }

        public static ChannelManageNoticeBoradcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChannelManageNoticeBoradcast) h.mergeFrom(new ChannelManageNoticeBoradcast(), r1);
        }

        public ChannelManageNoticeBoradcast clear() {
            this.opera = 0;
            this.op = false;
            this.uids = k.EMPTY_LONG_ARRAY;
            this.sid = 0;
            this.reason = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.opera;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L5:
            boolean r2 = this.op;
            if (r2 == false) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(2, r2);
        L8:
            long[] r3 = this.uids;
            if (r3 != null) goto L11;
        L17:
            long r4 = this.sid;
            if (r4 == 0) goto L21;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(4, r4);
        L21:
            if (this.reason.equals("") == false) goto L23;
            return r0;
        L23:
            return r0 + CodedOutputByteBufferNano.computeStringSize(5, this.reason);
        L11:
            if (r3.length <= 0) goto L17;
            int r5 = 0;
            int r6 = 0;
        L13:
            long[] r7 = this.uids;
            if (r5 >= r7.length) goto L16;
            r6 = r6 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r7[r5]);
            r5 = r5 + 1;
            goto L13
        L16:
            r0 = (r0 + r6) + (r7.length * 1);
            goto L17
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChannelManageNoticeBoradcast mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L55;
            if (r0 != 8) goto L7;
            int r1 = r7.readInt32();
            if (r1 == 0) goto L54;
            if (r1 == 1) goto L54;
            if (r1 != 2) goto L2;
        L54:
            this.opera = r1;
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.op = r7.readBool();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            int r2 = k.getRepeatedFieldArrayLength(r7, 24);
            long[] r3 = this.uids;
            if (r3 != null) goto L38;
            int r4 = 0;
        L39:
            int r5 = r2 + r4;
            long[] r6 = new long[r5];
            if (r4 == 0) goto L43;
            System.arraycopy(r3, 0, r6, 0, r4);
        L43:
            if (r4 >= (r5 - 1)) goto L45;
            r6[r4] = r7.readInt64();
            r7.readTag();
            r4 = r4 + 1;
            goto L43
        L45:
            r6[r4] = r7.readInt64();
            this.uids = r6;
            goto L2
        L38:
            r4 = r3.length;
            goto L39
        L11:
            if (r0 != 26) goto L13;
            int r8 = r7.pushLimit(r7.readRawVarint32());
            int r9 = r7.getPosition();
            int r10 = 0;
        L23:
            if (r7.getBytesUntilLimit() <= 0) goto L25;
            r7.readInt64();
            r10 = r10 + 1;
            goto L23
        L25:
            r7.rewindToPosition(r9);
            long[] r11 = this.uids;
            if (r11 != null) goto L28;
            int r12 = 0;
        L29:
            int r13 = r10 + r12;
            long[] r14 = new long[r13];
            if (r12 == 0) goto L32;
            System.arraycopy(r11, 0, r14, 0, r12);
        L32:
            if (r12 >= r13) goto L34;
            r14[r12] = r7.readInt64();
            r12 = r12 + 1;
            goto L32
        L34:
            this.uids = r14;
            r7.popLimit(r8);
            goto L2
        L28:
            r12 = r11.length;
            goto L29
        L13:
            if (r0 != 32) goto L15;
            this.sid = r7.readInt64();
            goto L2
        L15:
            if (r0 != 42) goto L17;
            this.reason = r7.readString();
            goto L2
        L17:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L55:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.opera;
            if (r0 == 0) goto L5;
            r6.writeInt32(1, r0);
        L5:
            boolean r1 = this.op;
            if (r1 == false) goto L8;
            r6.writeBool(2, r1);
        L8:
            long[] r2 = this.uids;
            if (r2 != null) goto L11;
        L16:
            long r3 = this.sid;
            if (r3 == 0) goto L20;
            r6.writeInt64(4, r3);
        L20:
            if (this.reason.equals("") == true) goto L22;
            r6.writeString(5, this.reason);
        L22:
            super.writeTo(r6);
            return;
        L11:
            if (r2.length <= 0) goto L16;
            int r4 = 0;
        L13:
            long[] r5 = this.uids;
            if (r4 >= r5.length) goto L16;
            r6.writeInt64(3, r5[r4]);
            r4 = r4 + 1;
            goto L13
        }
    }

    public static final class ChannelManager extends h {
        private static volatile ChannelManager[] _emptyArray;
        public int channelRole;
        public long sid;
        public LpfUser.UserInfo userInfo;

        public ChannelManager() {
            clear();
        }

        public static ChannelManager[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChannelManager[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChannelManager parseFrom(a r1) throws IOException {
            return new ChannelManager().mergeFrom(r1);
        }

        public static ChannelManager parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChannelManager) h.mergeFrom(new ChannelManager(), r1);
        }

        public ChannelManager clear() {
            this.sid = 0;
            this.channelRole = 0;
            this.userInfo = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.channelRole;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            LpfUser.UserInfo r3 = this.userInfo;
            if (r3 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChannelManager mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L28;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L26;
            if (r1 == 1) goto L26;
            if (r1 == 2) goto L26;
            if (r1 != 3) goto L2;
        L26:
            this.channelRole = r1;
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.userInfo != null) goto L16;
            this.userInfo = new LpfUser.UserInfo();
        L16:
            r3.readMessage(this.userInfo);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L28:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.channelRole;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            LpfUser.UserInfo r2 = this.userInfo;
            if (r2 == null) goto L11;
            r6.writeMessage(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class ChannelManagerRefreshNotice extends h {
        private static volatile ChannelManagerRefreshNotice[] _emptyArray;
        public ChannelManager[] channelManagerList;
        public long sid;

        public ChannelManagerRefreshNotice() {
            clear();
        }

        public static ChannelManagerRefreshNotice[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChannelManagerRefreshNotice[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChannelManagerRefreshNotice parseFrom(a r1) throws IOException {
            return new ChannelManagerRefreshNotice().mergeFrom(r1);
        }

        public static ChannelManagerRefreshNotice parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChannelManagerRefreshNotice) h.mergeFrom(new ChannelManagerRefreshNotice(), r1);
        }

        public ChannelManagerRefreshNotice clear() {
            this.sid = 0;
            this.channelManagerList = ChannelManager.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            ChannelManager[] r2 = this.channelManagerList;
            if (r2 != null) goto L8;
        L16:
            return r0;
        L8:
            if (r2.length <= 0) goto L16;
            int r3 = 0;
        L10:
            ChannelManager[] r4 = this.channelManagerList;
            if (r3 >= r4.length) goto L16;
            ChannelManager r5 = r4[r3];
            if (r5 == null) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(2, r5);
        L15:
            r3 = r3 + 1;
            goto L10
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChannelManagerRefreshNotice mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L23;
            if (r0 != 8) goto L7;
            this.sid = r6.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            int r1 = k.getRepeatedFieldArrayLength(r6, 18);
            ChannelManager[] r2 = this.channelManagerList;
            if (r2 != null) goto L14;
            int r3 = 0;
        L15:
            int r4 = r1 + r3;
            ChannelManager[] r5 = new ChannelManager[r4];
            if (r3 == 0) goto L19;
            System.arraycopy(r2, 0, r5, 0, r3);
        L19:
            if (r3 >= (r4 - 1)) goto L21;
            ChannelManager r7 = new ChannelManager();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L19
        L21:
            ChannelManager r8 = new ChannelManager();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.channelManagerList = r5;
            goto L2
        L14:
            r3 = r2.length;
            goto L15
        L9:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L23:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            ChannelManager[] r1 = this.channelManagerList;
            if (r1 != null) goto L8;
        L16:
            super.writeTo(r6);
            return;
        L8:
            if (r1.length <= 0) goto L16;
            int r2 = 0;
        L10:
            ChannelManager[] r3 = this.channelManagerList;
            if (r2 >= r3.length) goto L16;
            ChannelManager r4 = r3[r2];
            if (r4 == null) goto L15;
            r6.writeMessage(2, r4);
        L15:
            r2 = r2 + 1;
            goto L10
        }
    }

    public static final class ChannelUserCountBroadcast extends h {
        private static volatile ChannelUserCountBroadcast[] _emptyArray;
        public long sid;
        public String streamRoomId;
        public long userCount;

        public ChannelUserCountBroadcast() {
            clear();
        }

        public static ChannelUserCountBroadcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChannelUserCountBroadcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChannelUserCountBroadcast parseFrom(a r1) throws IOException {
            return new ChannelUserCountBroadcast().mergeFrom(r1);
        }

        public static ChannelUserCountBroadcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChannelUserCountBroadcast) h.mergeFrom(new ChannelUserCountBroadcast(), r1);
        }

        public ChannelUserCountBroadcast clear() {
            this.sid = 0;
            this.streamRoomId = "";
            this.userCount = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.streamRoomId.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.streamRoomId);
        L8:
            long r2 = this.userCount;
            if (r2 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChannelUserCountBroadcast mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.streamRoomId = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.userCount = r3.readInt64();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L6;
            r6.writeInt64(1, r0);
        L6:
            if (this.streamRoomId.equals("") == true) goto L8;
            r6.writeString(2, this.streamRoomId);
        L8:
            long r1 = this.userCount;
            if (r1 == 0) goto L11;
            r6.writeInt64(3, r1);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class ChannelUserNoticeBroadcast extends h {
        private static volatile ChannelUserNoticeBroadcast[] _emptyArray;
        public int userCount;
        public LpfUser.UserInfo[] users;

        public ChannelUserNoticeBroadcast() {
            clear();
        }

        public static ChannelUserNoticeBroadcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChannelUserNoticeBroadcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChannelUserNoticeBroadcast parseFrom(a r1) throws IOException {
            return new ChannelUserNoticeBroadcast().mergeFrom(r1);
        }

        public static ChannelUserNoticeBroadcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChannelUserNoticeBroadcast) h.mergeFrom(new ChannelUserNoticeBroadcast(), r1);
        }

        public ChannelUserNoticeBroadcast clear() {
            this.users = LpfUser.UserInfo.emptyArray();
            this.userCount = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LpfUser.UserInfo[] r1 = this.users;
            if (r1 != null) goto L5;
        L13:
            int r2 = this.userCount;
            if (r2 != 0) goto L16;
            return r0;
        L16:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L5:
            if (r1.length <= 0) goto L13;
            int r3 = 0;
        L7:
            LpfUser.UserInfo[] r4 = this.users;
            if (r3 >= r4.length) goto L13;
            LpfUser.UserInfo r5 = r4[r3];
            if (r5 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r5);
        L12:
            r3 = r3 + 1;
            goto L7
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChannelUserNoticeBroadcast mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L23;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            LpfUser.UserInfo[] r2 = this.users;
            if (r2 != null) goto L15;
            int r3 = 0;
        L16:
            int r4 = r1 + r3;
            LpfUser.UserInfo[] r5 = new LpfUser.UserInfo[r4];
            if (r3 == 0) goto L20;
            System.arraycopy(r2, 0, r5, 0, r3);
        L20:
            if (r3 >= (r4 - 1)) goto L22;
            LpfUser.UserInfo r7 = new LpfUser.UserInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L20
        L22:
            LpfUser.UserInfo r8 = new LpfUser.UserInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.users = r5;
            goto L2
        L15:
            r3 = r2.length;
            goto L16
        L7:
            if (r0 != 16) goto L9;
            this.userCount = r6.readInt32();
            goto L2
        L9:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L23:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            LpfUser.UserInfo[] r0 = this.users;
            if (r0 != null) goto L5;
        L13:
            int r1 = this.userCount;
            if (r1 == 0) goto L16;
            r4.writeInt32(2, r1);
        L16:
            super.writeTo(r4);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r2 = 0;
        L7:
            LpfUser.UserInfo[] r3 = this.users;
            if (r2 >= r3.length) goto L13;
            LpfUser.UserInfo r5 = r3[r2];
            if (r5 == null) goto L12;
            r4.writeMessage(1, r5);
        L12:
            r2 = r2 + 1;
            goto L7
        }
    }

    public static final class DisableUserReq extends h {
        private static volatile DisableUserReq[] _emptyArray;
        public long disableTime;
        public boolean op;
        public String reason;
        public long sid;
        public long[] uids;

        public DisableUserReq() {
            clear();
        }

        public static DisableUserReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new DisableUserReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static DisableUserReq parseFrom(a r1) throws IOException {
            return new DisableUserReq().mergeFrom(r1);
        }

        public static DisableUserReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (DisableUserReq) h.mergeFrom(new DisableUserReq(), r1);
        }

        public DisableUserReq clear() {
            this.sid = 0;
            this.uids = k.EMPTY_LONG_ARRAY;
            this.op = false;
            this.reason = "";
            this.disableTime = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long[] r2 = this.uids;
            if (r2 != null) goto L8;
        L14:
            boolean r3 = this.op;
            if (r3 == false) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(3, r3);
        L18:
            if (this.reason.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.reason);
        L20:
            long r4 = this.disableTime;
            if (r4 != 0) goto L23;
            return r0;
        L23:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(5, r4);
        L8:
            if (r2.length <= 0) goto L14;
            int r5 = 0;
            int r6 = 0;
        L10:
            long[] r7 = this.uids;
            if (r5 >= r7.length) goto L13;
            r6 = r6 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r7[r5]);
            r5 = r5 + 1;
            goto L10
        L13:
            r0 = (r0 + r6) + (r7.length * 1);
            goto L14
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public DisableUserReq mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L48;
            if (r0 != 8) goto L7;
            this.sid = r7.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = k.getRepeatedFieldArrayLength(r7, 16);
            long[] r2 = this.uids;
            if (r2 != null) goto L39;
            int r3 = 0;
        L40:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L44;
            System.arraycopy(r2, 0, r5, 0, r3);
        L44:
            if (r3 >= (r4 - 1)) goto L46;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L44
        L46:
            r5[r3] = r7.readInt64();
            this.uids = r5;
            goto L2
        L39:
            r3 = r2.length;
            goto L40
        L9:
            if (r0 != 18) goto L11;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L24:
            if (r7.getBytesUntilLimit() <= 0) goto L26;
            r7.readInt64();
            r9 = r9 + 1;
            goto L24
        L26:
            r7.rewindToPosition(r8);
            long[] r10 = this.uids;
            if (r10 != null) goto L29;
            int r11 = 0;
        L30:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L33;
            System.arraycopy(r10, 0, r13, 0, r11);
        L33:
            if (r11 >= r12) goto L35;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L33
        L35:
            this.uids = r13;
            r7.popLimit(r6);
            goto L2
        L29:
            r11 = r10.length;
            goto L30
        L11:
            if (r0 != 24) goto L13;
            this.op = r7.readBool();
            goto L2
        L13:
            if (r0 != 34) goto L15;
            this.reason = r7.readString();
            goto L2
        L15:
            if (r0 != 40) goto L17;
            this.disableTime = r7.readInt64();
            goto L2
        L17:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L48:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r8) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r8.writeInt64(1, r0);
        L5:
            long[] r1 = this.uids;
            if (r1 != null) goto L8;
        L13:
            boolean r2 = this.op;
            if (r2 == false) goto L17;
            r8.writeBool(3, r2);
        L17:
            if (this.reason.equals("") == true) goto L19;
            r8.writeString(4, this.reason);
        L19:
            long r3 = this.disableTime;
            if (r3 == 0) goto L22;
            r8.writeInt64(5, r3);
        L22:
            super.writeTo(r8);
            return;
        L8:
            if (r1.length <= 0) goto L13;
            int r4 = 0;
        L10:
            long[] r5 = this.uids;
            if (r4 >= r5.length) goto L13;
            r8.writeInt64(2, r5[r4]);
            r4 = r4 + 1;
            goto L10
        }
    }

    public static final class DisableUserResp extends h {
        private static volatile DisableUserResp[] _emptyArray;
        public int code;
        public FailUser[] failUids;
        public String message;
        public long[] successUids;

        public DisableUserResp() {
            clear();
        }

        public static DisableUserResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new DisableUserResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static DisableUserResp parseFrom(a r1) throws IOException {
            return new DisableUserResp().mergeFrom(r1);
        }

        public static DisableUserResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (DisableUserResp) h.mergeFrom(new DisableUserResp(), r1);
        }

        public DisableUserResp clear() {
            this.code = 0;
            this.message = "";
            this.successUids = k.EMPTY_LONG_ARRAY;
            this.failUids = FailUser.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            long[] r2 = this.successUids;
            int r3 = 0;
            if (r2 != null) goto L11;
        L17:
            FailUser[] r4 = this.failUids;
            if (r4 != null) goto L20;
        L27:
            return r0;
        L20:
            if (r4.length <= 0) goto L27;
        L21:
            FailUser[] r5 = this.failUids;
            if (r3 >= r5.length) goto L27;
            FailUser r6 = r5[r3];
            if (r6 == null) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(4, r6);
        L26:
            r3 = r3 + 1;
            goto L21
        L11:
            if (r2.length <= 0) goto L17;
            int r7 = 0;
            int r8 = 0;
        L13:
            long[] r9 = this.successUids;
            if (r7 >= r9.length) goto L16;
            r8 = r8 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r9[r7]);
            r7 = r7 + 1;
            goto L13
        L16:
            r0 = (r0 + r8) + (r9.length * 1);
            goto L17
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public DisableUserResp mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L55;
            if (r0 != 8) goto L7;
            this.code = r7.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r7.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r7, 24);
            long[] r2 = this.successUids;
            if (r2 != null) goto L45;
            int r3 = 0;
        L46:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L50;
            System.arraycopy(r2, 0, r5, 0, r3);
        L50:
            if (r3 >= (r4 - 1)) goto L52;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L50
        L52:
            r5[r3] = r7.readInt64();
            this.successUids = r5;
            goto L2
        L45:
            r3 = r2.length;
            goto L46
        L11:
            if (r0 != 26) goto L13;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L30:
            if (r7.getBytesUntilLimit() <= 0) goto L32;
            r7.readInt64();
            r9 = r9 + 1;
            goto L30
        L32:
            r7.rewindToPosition(r8);
            long[] r10 = this.successUids;
            if (r10 != null) goto L35;
            int r11 = 0;
        L36:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L39;
            System.arraycopy(r10, 0, r13, 0, r11);
        L39:
            if (r11 >= r12) goto L41;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L39
        L41:
            this.successUids = r13;
            r7.popLimit(r6);
            goto L2
        L35:
            r11 = r10.length;
            goto L36
        L13:
            if (r0 != 34) goto L15;
            int r14 = k.getRepeatedFieldArrayLength(r7, 34);
            FailUser[] r15 = this.failUids;
            if (r15 != null) goto L20;
            int r16 = 0;
        L21:
            int r17 = r14 + r16;
            FailUser[] r18 = new FailUser[r17];
            if (r16 == 0) goto L25;
            System.arraycopy(r15, 0, r18, 0, r16);
        L25:
            if (r16 >= (r17 - 1)) goto L27;
            FailUser r19 = new FailUser();
            r18[r16] = r19;
            r7.readMessage(r19);
            r7.readTag();
            r16 = r16 + 1;
            goto L25
        L27:
            FailUser r20 = new FailUser();
            r18[r16] = r20;
            r7.readMessage(r20);
            this.failUids = r18;
            goto L2
        L20:
            r16 = r15.length;
            goto L21
        L15:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L55:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r7.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r7.writeString(2, this.message);
        L8:
            long[] r1 = this.successUids;
            int r2 = 0;
            if (r1 != null) goto L11;
        L16:
            FailUser[] r3 = this.failUids;
            if (r3 != null) goto L19;
        L26:
            super.writeTo(r7);
            return;
        L19:
            if (r3.length <= 0) goto L26;
        L20:
            FailUser[] r4 = this.failUids;
            if (r2 >= r4.length) goto L26;
            FailUser r5 = r4[r2];
            if (r5 == null) goto L25;
            r7.writeMessage(4, r5);
        L25:
            r2 = r2 + 1;
            goto L20
        L11:
            if (r1.length <= 0) goto L16;
            int r6 = 0;
        L13:
            long[] r8 = this.successUids;
            if (r6 >= r8.length) goto L16;
            r7.writeInt64(3, r8[r6]);
            r6 = r6 + 1;
            goto L13
        }
    }

    public static final class EditChannelManagerReq extends h {
        private static volatile EditChannelManagerReq[] _emptyArray;
        public boolean op;
        public long sid;
        public long targetUid;

        public EditChannelManagerReq() {
            clear();
        }

        public static EditChannelManagerReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EditChannelManagerReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EditChannelManagerReq parseFrom(a r1) throws IOException {
            return new EditChannelManagerReq().mergeFrom(r1);
        }

        public static EditChannelManagerReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EditChannelManagerReq) h.mergeFrom(new EditChannelManagerReq(), r1);
        }

        public EditChannelManagerReq clear() {
            this.sid = 0;
            this.targetUid = 0;
            this.op = false;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.targetUid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            boolean r3 = this.op;
            if (r3 == true) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EditChannelManagerReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.targetUid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.op = r3.readBool();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.targetUid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            boolean r2 = this.op;
            if (r2 == false) goto L11;
            r6.writeBool(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class EditChannelManagerResp extends h {
        private static volatile EditChannelManagerResp[] _emptyArray;
        public int code;
        public String message;

        public EditChannelManagerResp() {
            clear();
        }

        public static EditChannelManagerResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EditChannelManagerResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EditChannelManagerResp parseFrom(a r1) throws IOException {
            return new EditChannelManagerResp().mergeFrom(r1);
        }

        public static EditChannelManagerResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EditChannelManagerResp) h.mergeFrom(new EditChannelManagerResp(), r1);
        }

        public EditChannelManagerResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EditChannelManagerResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class EditChannelPasswordReq extends h {
        private static volatile EditChannelPasswordReq[] _emptyArray;
        public String password;
        public long sid;

        public EditChannelPasswordReq() {
            clear();
        }

        public static EditChannelPasswordReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EditChannelPasswordReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EditChannelPasswordReq parseFrom(a r1) throws IOException {
            return new EditChannelPasswordReq().mergeFrom(r1);
        }

        public static EditChannelPasswordReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EditChannelPasswordReq) h.mergeFrom(new EditChannelPasswordReq(), r1);
        }

        public EditChannelPasswordReq clear() {
            this.sid = 0;
            this.password = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.password.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.password);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EditChannelPasswordReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.password = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L6;
            r6.writeInt64(1, r0);
        L6:
            if (this.password.equals("") == true) goto L8;
            r6.writeString(2, this.password);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class EditChannelPasswordResp extends h {
        private static volatile EditChannelPasswordResp[] _emptyArray;
        public int code;
        public String message;
        public long sid;

        public EditChannelPasswordResp() {
            clear();
        }

        public static EditChannelPasswordResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EditChannelPasswordResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EditChannelPasswordResp parseFrom(a r1) throws IOException {
            return new EditChannelPasswordResp().mergeFrom(r1);
        }

        public static EditChannelPasswordResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EditChannelPasswordResp) h.mergeFrom(new EditChannelPasswordResp(), r1);
        }

        public EditChannelPasswordResp clear() {
            this.code = 0;
            this.message = "";
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            long r2 = this.sid;
            if (r2 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EditChannelPasswordResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.sid = r3.readInt64();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r6.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r6.writeString(2, this.message);
        L8:
            long r1 = this.sid;
            if (r1 == 0) goto L11;
            r6.writeInt64(3, r1);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class EditChannelReq extends h {
        private static volatile EditChannelReq[] _emptyArray;
        public long sid;
        public String title;

        public EditChannelReq() {
            clear();
        }

        public static EditChannelReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EditChannelReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EditChannelReq parseFrom(a r1) throws IOException {
            return new EditChannelReq().mergeFrom(r1);
        }

        public static EditChannelReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EditChannelReq) h.mergeFrom(new EditChannelReq(), r1);
        }

        public EditChannelReq clear() {
            this.sid = 0;
            this.title = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.title.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.title);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EditChannelReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.title = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L6;
            r6.writeInt64(1, r0);
        L6:
            if (this.title.equals("") == true) goto L8;
            r6.writeString(2, this.title);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class EditChannelResp extends h {
        private static volatile EditChannelResp[] _emptyArray;
        public int code;
        public String message;
        public long sid;

        public EditChannelResp() {
            clear();
        }

        public static EditChannelResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EditChannelResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EditChannelResp parseFrom(a r1) throws IOException {
            return new EditChannelResp().mergeFrom(r1);
        }

        public static EditChannelResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EditChannelResp) h.mergeFrom(new EditChannelResp(), r1);
        }

        public EditChannelResp clear() {
            this.code = 0;
            this.message = "";
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            long r2 = this.sid;
            if (r2 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EditChannelResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.sid = r3.readInt64();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r6.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r6.writeString(2, this.message);
        L8:
            long r1 = this.sid;
            if (r1 == 0) goto L11;
            r6.writeInt64(3, r1);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class EntranceChannelNoticeBroadcast extends h {
        private static volatile EntranceChannelNoticeBroadcast[] _emptyArray;
        public String anchorName;
        public long anchorUid;
        public String channelName;
        public String extend;
        public boolean op;
        public long sid;
        public long uid;
        public String userName;

        public EntranceChannelNoticeBroadcast() {
            clear();
        }

        public static EntranceChannelNoticeBroadcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EntranceChannelNoticeBroadcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EntranceChannelNoticeBroadcast parseFrom(a r1) throws IOException {
            return new EntranceChannelNoticeBroadcast().mergeFrom(r1);
        }

        public static EntranceChannelNoticeBroadcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EntranceChannelNoticeBroadcast) h.mergeFrom(new EntranceChannelNoticeBroadcast(), r1);
        }

        public EntranceChannelNoticeBroadcast clear() {
            this.uid = 0;
            this.userName = "";
            this.anchorUid = 0;
            this.anchorName = "";
            this.sid = 0;
            this.channelName = "";
            this.op = false;
            this.extend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.userName.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.userName);
        L8:
            long r5 = this.anchorUid;
            if (r5 == 0) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(3, r5);
        L12:
            if (this.anchorName.equals("") == true) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.anchorName);
        L14:
            long r6 = this.sid;
            if (r6 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(5, r6);
        L18:
            if (this.channelName.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.channelName);
        L20:
            boolean r2 = this.op;
            if (r2 == false) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(7, r2);
        L24:
            if (this.extend.equals("") == false) goto L26;
            return r0;
        L26:
            return r0 + CodedOutputByteBufferNano.computeStringSize(8, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EntranceChannelNoticeBroadcast mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L31;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.userName = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.anchorUid = r3.readInt64();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.anchorName = r3.readString();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.sid = r3.readInt64();
            goto L2
        L15:
            if (r0 != 50) goto L17;
            this.channelName = r3.readString();
            goto L2
        L17:
            if (r0 != 56) goto L19;
            this.op = r3.readBool();
            goto L2
        L19:
            if (r0 != 66) goto L21;
            this.extend = r3.readString();
            goto L2
        L21:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L31:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L6;
            r7.writeInt64(1, r0);
        L6:
            if (this.userName.equals("") == true) goto L8;
            r7.writeString(2, this.userName);
        L8:
            long r4 = this.anchorUid;
            if (r4 == 0) goto L12;
            r7.writeInt64(3, r4);
        L12:
            if (this.anchorName.equals("") == true) goto L14;
            r7.writeString(4, this.anchorName);
        L14:
            long r5 = this.sid;
            if (r5 == 0) goto L18;
            r7.writeInt64(5, r5);
        L18:
            if (this.channelName.equals("") == true) goto L20;
            r7.writeString(6, this.channelName);
        L20:
            boolean r1 = this.op;
            if (r1 == false) goto L24;
            r7.writeBool(7, r1);
        L24:
            if (this.extend.equals("") == true) goto L26;
            r7.writeString(8, this.extend);
        L26:
            super.writeTo(r7);
        }
    }

    public static final class EntranceChannelReq extends h {
        private static volatile EntranceChannelReq[] _emptyArray;
        public String anchorName;
        public long anchorUid;
        public String channelName;
        public String extend;
        public boolean op;
        public String password;
        public String positionToken;
        public long sid;
        public String token;
        public long uid;
        public String userName;

        public EntranceChannelReq() {
            clear();
        }

        public static EntranceChannelReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EntranceChannelReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EntranceChannelReq parseFrom(a r1) throws IOException {
            return new EntranceChannelReq().mergeFrom(r1);
        }

        public static EntranceChannelReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EntranceChannelReq) h.mergeFrom(new EntranceChannelReq(), r1);
        }

        public EntranceChannelReq clear() {
            this.uid = 0;
            this.userName = "";
            this.anchorUid = 0;
            this.anchorName = "";
            this.sid = 0;
            this.channelName = "";
            this.op = false;
            this.password = "";
            this.token = "";
            this.positionToken = "";
            this.extend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.userName.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.userName);
        L8:
            long r5 = this.anchorUid;
            if (r5 == 0) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(3, r5);
        L12:
            if (this.anchorName.equals("") == true) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.anchorName);
        L14:
            long r6 = this.sid;
            if (r6 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(5, r6);
        L18:
            if (this.channelName.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.channelName);
        L20:
            boolean r2 = this.op;
            if (r2 == false) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(7, r2);
        L24:
            if (this.password.equals("") == true) goto L27;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(8, this.password);
        L27:
            if (this.token.equals("") == true) goto L30;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(9, this.token);
        L30:
            if (this.positionToken.equals("") == true) goto L33;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(10, this.positionToken);
        L33:
            if (this.extend.equals("") == false) goto L35;
            return r0;
        L35:
            return r0 + CodedOutputByteBufferNano.computeStringSize(11, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EntranceChannelReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            switch(r0) {
                case 0: goto L18;
                case 8: goto L17;
                case 18: goto L16;
                case 24: goto L15;
                case 34: goto L14;
                case 40: goto L13;
                case 50: goto L12;
                case 56: goto L11;
                case 66: goto L10;
                case 74: goto L9;
                case 82: goto L8;
                case 90: goto L7;
                default: goto L5;
            };
        L7:
            this.extend = r3.readString();
            goto L2
        L8:
            this.positionToken = r3.readString();
            goto L2
        L9:
            this.token = r3.readString();
            goto L2
        L10:
            this.password = r3.readString();
            goto L2
        L11:
            this.op = r3.readBool();
            goto L2
        L12:
            this.channelName = r3.readString();
            goto L2
        L13:
            this.sid = r3.readInt64();
            goto L2
        L14:
            this.anchorName = r3.readString();
            goto L2
        L15:
            this.anchorUid = r3.readInt64();
            goto L2
        L16:
            this.userName = r3.readString();
            goto L2
        L17:
            this.uid = r3.readInt64();
            goto L2
        L18:
            return this;
        L5:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L6;
            r7.writeInt64(1, r0);
        L6:
            if (this.userName.equals("") == true) goto L8;
            r7.writeString(2, this.userName);
        L8:
            long r4 = this.anchorUid;
            if (r4 == 0) goto L12;
            r7.writeInt64(3, r4);
        L12:
            if (this.anchorName.equals("") == true) goto L14;
            r7.writeString(4, this.anchorName);
        L14:
            long r5 = this.sid;
            if (r5 == 0) goto L18;
            r7.writeInt64(5, r5);
        L18:
            if (this.channelName.equals("") == true) goto L20;
            r7.writeString(6, this.channelName);
        L20:
            boolean r1 = this.op;
            if (r1 == false) goto L24;
            r7.writeBool(7, r1);
        L24:
            if (this.password.equals("") == true) goto L27;
            r7.writeString(8, this.password);
        L27:
            if (this.token.equals("") == true) goto L30;
            r7.writeString(9, this.token);
        L30:
            if (this.positionToken.equals("") == true) goto L33;
            r7.writeString(10, this.positionToken);
        L33:
            if (this.extend.equals("") == true) goto L35;
            r7.writeString(11, this.extend);
        L35:
            super.writeTo(r7);
        }
    }

    public static final class EntranceChannelResp extends h {
        private static volatile EntranceChannelResp[] _emptyArray;
        public int code;
        public int liveBzType;
        public String message;

        public EntranceChannelResp() {
            clear();
        }

        public static EntranceChannelResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EntranceChannelResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EntranceChannelResp parseFrom(a r1) throws IOException {
            return new EntranceChannelResp().mergeFrom(r1);
        }

        public static EntranceChannelResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EntranceChannelResp) h.mergeFrom(new EntranceChannelResp(), r1);
        }

        public EntranceChannelResp clear() {
            this.code = 0;
            this.message = "";
            this.liveBzType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            int r2 = this.liveBzType;
            if (r2 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EntranceChannelResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.liveBzType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            int r1 = this.liveBzType;
            if (r1 == 0) goto L11;
            r3.writeInt32(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class FailUser extends h {
        private static volatile FailUser[] _emptyArray;
        public String reason;
        public long uid;

        public FailUser() {
            clear();
        }

        public static FailUser[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new FailUser[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static FailUser parseFrom(a r1) throws IOException {
            return new FailUser().mergeFrom(r1);
        }

        public static FailUser parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (FailUser) h.mergeFrom(new FailUser(), r1);
        }

        public FailUser clear() {
            this.uid = 0;
            this.reason = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.reason.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.reason);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public FailUser mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.reason = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L6;
            r6.writeInt64(1, r0);
        L6:
            if (this.reason.equals("") == true) goto L8;
            r6.writeString(2, this.reason);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class GetChannelManagersReq extends h {
        private static volatile GetChannelManagersReq[] _emptyArray;
        public long sid;

        public GetChannelManagersReq() {
            clear();
        }

        public static GetChannelManagersReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetChannelManagersReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetChannelManagersReq parseFrom(a r1) throws IOException {
            return new GetChannelManagersReq().mergeFrom(r1);
        }

        public static GetChannelManagersReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetChannelManagersReq) h.mergeFrom(new GetChannelManagersReq(), r1);
        }

        public GetChannelManagersReq clear() {
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 != 0) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetChannelManagersReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            super.writeTo(r6);
        }
    }

    public static final class GetChannelManagersResp extends h {
        private static volatile GetChannelManagersResp[] _emptyArray;
        public ChannelManager[] channelManagers;
        public int code;
        public String message;

        public GetChannelManagersResp() {
            clear();
        }

        public static GetChannelManagersResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetChannelManagersResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetChannelManagersResp parseFrom(a r1) throws IOException {
            return new GetChannelManagersResp().mergeFrom(r1);
        }

        public static GetChannelManagersResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetChannelManagersResp) h.mergeFrom(new GetChannelManagersResp(), r1);
        }

        public GetChannelManagersResp clear() {
            this.code = 0;
            this.message = "";
            this.channelManagers = ChannelManager.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            ChannelManager[] r2 = this.channelManagers;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            ChannelManager[] r4 = this.channelManagers;
            if (r3 >= r4.length) goto L19;
            ChannelManager r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetChannelManagersResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            ChannelManager[] r2 = this.channelManagers;
            if (r2 != null) goto L16;
            int r3 = 0;
        L17:
            int r4 = r1 + r3;
            ChannelManager[] r5 = new ChannelManager[r4];
            if (r3 == 0) goto L21;
            System.arraycopy(r2, 0, r5, 0, r3);
        L21:
            if (r3 >= (r4 - 1)) goto L23;
            ChannelManager r7 = new ChannelManager();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L21
        L23:
            ChannelManager r8 = new ChannelManager();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.channelManagers = r5;
            goto L2
        L16:
            r3 = r2.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L26:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            ChannelManager[] r1 = this.channelManagers;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            ChannelManager[] r3 = this.channelManagers;
            if (r2 >= r3.length) goto L19;
            ChannelManager r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class GetChannelUsersReq extends h {
        private static volatile GetChannelUsersReq[] _emptyArray;
        public int count;
        public int offset;
        public long sid;

        public GetChannelUsersReq() {
            clear();
        }

        public static GetChannelUsersReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetChannelUsersReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetChannelUsersReq parseFrom(a r1) throws IOException {
            return new GetChannelUsersReq().mergeFrom(r1);
        }

        public static GetChannelUsersReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetChannelUsersReq) h.mergeFrom(new GetChannelUsersReq(), r1);
        }

        public GetChannelUsersReq clear() {
            this.sid = 0;
            this.offset = 0;
            this.count = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.offset;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.count;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetChannelUsersReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.offset = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.count = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.offset;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            int r2 = this.count;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class GetChannelUsersResp extends h {
        private static volatile GetChannelUsersResp[] _emptyArray;
        public int code;
        public String message;
        public int userCount;
        public Map<Long, String> userExtendInfo;
        public LpfUser.UserInfo[] users;

        public GetChannelUsersResp() {
            clear();
        }

        public static GetChannelUsersResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetChannelUsersResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetChannelUsersResp parseFrom(a r1) throws IOException {
            return new GetChannelUsersResp().mergeFrom(r1);
        }

        public static GetChannelUsersResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetChannelUsersResp) h.mergeFrom(new GetChannelUsersResp(), r1);
        }

        public GetChannelUsersResp clear() {
            this.code = 0;
            this.message = "";
            this.users = LpfUser.UserInfo.emptyArray();
            this.userExtendInfo = null;
            this.userCount = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            LpfUser.UserInfo[] r2 = this.users;
            if (r2 != null) goto L11;
        L19:
            Map<Long, String> r3 = this.userExtendInfo;
            if (r3 == null) goto L22;
            r0 = r0 + f.computeMapFieldSize(r3, 4, 3, 9);
        L22:
            int r4 = this.userCount;
            if (r4 != 0) goto L25;
            return r0;
        L25:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(5, r4);
        L11:
            if (r2.length <= 0) goto L19;
            int r5 = 0;
        L13:
            LpfUser.UserInfo[] r6 = this.users;
            if (r5 >= r6.length) goto L19;
            LpfUser.UserInfo r7 = r6[r5];
            if (r7 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r7);
        L18:
            r5 = r5 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetChannelUsersResp mergeFrom(a r10) throws IOException {
            g.c r8 = g.getMapFactory();
        L3:
            int r0 = r10.readTag();
            if (r0 == 0) goto L33;
            if (r0 != 8) goto L8;
            this.code = r10.readInt32();
            goto L3
        L8:
            if (r0 != 18) goto L10;
            this.message = r10.readString();
            goto L3
        L10:
            if (r0 != 26) goto L12;
            int r1 = k.getRepeatedFieldArrayLength(r10, 26);
            LpfUser.UserInfo[] r2 = this.users;
            if (r2 != null) goto L23;
            int r3 = 0;
        L24:
            int r4 = r1 + r3;
            LpfUser.UserInfo[] r5 = new LpfUser.UserInfo[r4];
            if (r3 == 0) goto L28;
            System.arraycopy(r2, 0, r5, 0, r3);
        L28:
            if (r3 >= (r4 - 1)) goto L30;
            LpfUser.UserInfo r6 = new LpfUser.UserInfo();
            r5[r3] = r6;
            r10.readMessage(r6);
            r10.readTag();
            r3 = r3 + 1;
            goto L28
        L30:
            LpfUser.UserInfo r7 = new LpfUser.UserInfo();
            r5[r3] = r7;
            r10.readMessage(r7);
            this.users = r5;
            goto L3
        L23:
            r3 = r2.length;
            goto L24
        L12:
            if (r0 != 34) goto L14;
            this.userExtendInfo = f.mergeMapEntry(r10, this.userExtendInfo, r8, 3, 9, null, 8, 18);
            goto L3
        L14:
            if (r0 != 40) goto L16;
            this.userCount = r10.readInt32();
            goto L3
        L16:
            if (k.parseUnknownField(r10, r0) == true) goto L3;
            return this;
        L33:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r5.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r5.writeString(2, this.message);
        L8:
            LpfUser.UserInfo[] r1 = this.users;
            if (r1 != null) goto L11;
        L19:
            Map<Long, String> r2 = this.userExtendInfo;
            if (r2 == null) goto L22;
            f.serializeMapField(r5, r2, 4, 3, 9);
        L22:
            int r3 = this.userCount;
            if (r3 == 0) goto L25;
            r5.writeInt32(5, r3);
        L25:
            super.writeTo(r5);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r4 = 0;
        L13:
            LpfUser.UserInfo[] r6 = this.users;
            if (r4 >= r6.length) goto L19;
            LpfUser.UserInfo r7 = r6[r4];
            if (r7 == null) goto L18;
            r5.writeMessage(3, r7);
        L18:
            r4 = r4 + 1;
            goto L13
        }
    }

    public static final class GetDisableTextUsersReq extends h {
        private static volatile GetDisableTextUsersReq[] _emptyArray;
        public long sid;

        public GetDisableTextUsersReq() {
            clear();
        }

        public static GetDisableTextUsersReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetDisableTextUsersReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetDisableTextUsersReq parseFrom(a r1) throws IOException {
            return new GetDisableTextUsersReq().mergeFrom(r1);
        }

        public static GetDisableTextUsersReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetDisableTextUsersReq) h.mergeFrom(new GetDisableTextUsersReq(), r1);
        }

        public GetDisableTextUsersReq clear() {
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 != 0) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetDisableTextUsersReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            super.writeTo(r6);
        }
    }

    public static final class GetDisableTextUsersResp extends h {
        private static volatile GetDisableTextUsersResp[] _emptyArray;
        public int code;
        public String message;
        public LpfUser.UserInfo[] users;

        public GetDisableTextUsersResp() {
            clear();
        }

        public static GetDisableTextUsersResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetDisableTextUsersResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetDisableTextUsersResp parseFrom(a r1) throws IOException {
            return new GetDisableTextUsersResp().mergeFrom(r1);
        }

        public static GetDisableTextUsersResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetDisableTextUsersResp) h.mergeFrom(new GetDisableTextUsersResp(), r1);
        }

        public GetDisableTextUsersResp clear() {
            this.code = 0;
            this.message = "";
            this.users = LpfUser.UserInfo.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            LpfUser.UserInfo[] r2 = this.users;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            LpfUser.UserInfo[] r4 = this.users;
            if (r3 >= r4.length) goto L19;
            LpfUser.UserInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetDisableTextUsersResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            LpfUser.UserInfo[] r2 = this.users;
            if (r2 != null) goto L16;
            int r3 = 0;
        L17:
            int r4 = r1 + r3;
            LpfUser.UserInfo[] r5 = new LpfUser.UserInfo[r4];
            if (r3 == 0) goto L21;
            System.arraycopy(r2, 0, r5, 0, r3);
        L21:
            if (r3 >= (r4 - 1)) goto L23;
            LpfUser.UserInfo r7 = new LpfUser.UserInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L21
        L23:
            LpfUser.UserInfo r8 = new LpfUser.UserInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.users = r5;
            goto L2
        L16:
            r3 = r2.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L26:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            LpfUser.UserInfo[] r1 = this.users;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            LpfUser.UserInfo[] r3 = this.users;
            if (r2 >= r3.length) goto L19;
            LpfUser.UserInfo r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class HeartbeatReq extends h {
        private static volatile HeartbeatReq[] _emptyArray;
        public long anchorUid;
        public long sid;
        public long uid;

        public HeartbeatReq() {
            clear();
        }

        public static HeartbeatReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new HeartbeatReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static HeartbeatReq parseFrom(a r1) throws IOException {
            return new HeartbeatReq().mergeFrom(r1);
        }

        public static HeartbeatReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (HeartbeatReq) h.mergeFrom(new HeartbeatReq(), r1);
        }

        public HeartbeatReq clear() {
            this.uid = 0;
            this.anchorUid = 0;
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.anchorUid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            long r3 = this.sid;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public HeartbeatReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.anchorUid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.sid = r3.readInt64();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.anchorUid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            long r2 = this.sid;
            if (r2 == 0) goto L11;
            r6.writeInt64(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class HeartbeatResp extends h {
        private static volatile HeartbeatResp[] _emptyArray;
        public int code;
        public String message;

        public HeartbeatResp() {
            clear();
        }

        public static HeartbeatResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new HeartbeatResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static HeartbeatResp parseFrom(a r1) throws IOException {
            return new HeartbeatResp().mergeFrom(r1);
        }

        public static HeartbeatResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (HeartbeatResp) h.mergeFrom(new HeartbeatResp(), r1);
        }

        public HeartbeatResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public HeartbeatResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class InviteUserToChannelNotice extends h {
        private static volatile InviteUserToChannelNotice[] _emptyArray;
        public long anchorUid;
        public String extend;
        public int liveBzType;
        public long noticeId;
        public String serverExtend;
        public long sid;
        public String token;

        public InviteUserToChannelNotice() {
            clear();
        }

        public static InviteUserToChannelNotice[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteUserToChannelNotice[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteUserToChannelNotice parseFrom(a r1) throws IOException {
            return new InviteUserToChannelNotice().mergeFrom(r1);
        }

        public static InviteUserToChannelNotice parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteUserToChannelNotice) h.mergeFrom(new InviteUserToChannelNotice(), r1);
        }

        public InviteUserToChannelNotice clear() {
            this.anchorUid = 0;
            this.sid = 0;
            this.token = "";
            this.extend = "";
            this.liveBzType = 0;
            this.serverExtend = "";
            this.noticeId = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.anchorUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 == 0) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L9:
            if (this.token.equals("") == true) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.token);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.extend);
        L14:
            int r3 = this.liveBzType;
            if (r3 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r3);
        L18:
            if (this.serverExtend.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.serverExtend);
        L20:
            long r4 = this.noticeId;
            if (r4 != 0) goto L23;
            return r0;
        L23:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(7, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteUserToChannelNotice mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L28;
            if (r0 != 8) goto L7;
            this.anchorUid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.token = r3.readString();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.extend = r3.readString();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.liveBzType = r3.readInt32();
            goto L2
        L15:
            if (r0 != 50) goto L17;
            this.serverExtend = r3.readString();
            goto L2
        L17:
            if (r0 != 56) goto L19;
            this.noticeId = r3.readInt64();
            goto L2
        L19:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L28:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.anchorUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L9;
            r6.writeInt64(2, r1);
        L9:
            if (this.token.equals("") == true) goto L12;
            r6.writeString(3, this.token);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r6.writeString(4, this.extend);
        L14:
            int r2 = this.liveBzType;
            if (r2 == 0) goto L18;
            r6.writeInt32(5, r2);
        L18:
            if (this.serverExtend.equals("") == true) goto L20;
            r6.writeString(6, this.serverExtend);
        L20:
            long r3 = this.noticeId;
            if (r3 == 0) goto L23;
            r6.writeInt64(7, r3);
        L23:
            super.writeTo(r6);
        }
    }

    public static final class InviteUserToChannelReq extends h {
        private static volatile InviteUserToChannelReq[] _emptyArray;
        public long anchorUid;
        public String extend;
        public long sid;
        public long[] toUids;

        public InviteUserToChannelReq() {
            clear();
        }

        public static InviteUserToChannelReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteUserToChannelReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteUserToChannelReq parseFrom(a r1) throws IOException {
            return new InviteUserToChannelReq().mergeFrom(r1);
        }

        public static InviteUserToChannelReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteUserToChannelReq) h.mergeFrom(new InviteUserToChannelReq(), r1);
        }

        public InviteUserToChannelReq clear() {
            this.anchorUid = 0;
            this.sid = 0;
            this.toUids = k.EMPTY_LONG_ARRAY;
            this.extend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.anchorUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            long[] r3 = this.toUids;
            if (r3 == null) goto L18;
            if (r3.length <= 0) goto L18;
            int r4 = 0;
            int r5 = 0;
        L13:
            long[] r6 = this.toUids;
            if (r4 >= r6.length) goto L16;
            r5 = r5 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r6[r4]);
            r4 = r4 + 1;
            goto L13
        L16:
            r0 = (r0 + r5) + (r6.length * 1);
        L18:
            if (this.extend.equals("") == false) goto L20;
            return r0;
        L20:
            return r0 + CodedOutputByteBufferNano.computeStringSize(4, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteUserToChannelReq mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L45;
            if (r0 != 8) goto L7;
            this.anchorUid = r7.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r7.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r7, 24);
            long[] r2 = this.toUids;
            if (r2 != null) goto L35;
            int r3 = 0;
        L36:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L40;
            System.arraycopy(r2, 0, r5, 0, r3);
        L40:
            if (r3 >= (r4 - 1)) goto L42;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L40
        L42:
            r5[r3] = r7.readInt64();
            this.toUids = r5;
            goto L2
        L35:
            r3 = r2.length;
            goto L36
        L11:
            if (r0 != 26) goto L13;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L20:
            if (r7.getBytesUntilLimit() <= 0) goto L22;
            r7.readInt64();
            r9 = r9 + 1;
            goto L20
        L22:
            r7.rewindToPosition(r8);
            long[] r10 = this.toUids;
            if (r10 != null) goto L25;
            int r11 = 0;
        L26:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L29;
            System.arraycopy(r10, 0, r13, 0, r11);
        L29:
            if (r11 >= r12) goto L31;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L29
        L31:
            this.toUids = r13;
            r7.popLimit(r6);
            goto L2
        L25:
            r11 = r10.length;
            goto L26
        L13:
            if (r0 != 34) goto L15;
            this.extend = r7.readString();
            goto L2
        L15:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L45:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.anchorUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            long[] r2 = this.toUids;
            if (r2 == null) goto L17;
            if (r2.length <= 0) goto L17;
            int r3 = 0;
        L13:
            long[] r4 = this.toUids;
            if (r3 >= r4.length) goto L17;
            r6.writeInt64(3, r4[r3]);
            r3 = r3 + 1;
        L17:
            if (this.extend.equals("") == true) goto L19;
            r6.writeString(4, this.extend);
        L19:
            super.writeTo(r6);
        }
    }

    public static final class InviteUserToChannelResp extends h {
        private static volatile InviteUserToChannelResp[] _emptyArray;
        public int code;
        public String message;

        public InviteUserToChannelResp() {
            clear();
        }

        public static InviteUserToChannelResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteUserToChannelResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteUserToChannelResp parseFrom(a r1) throws IOException {
            return new InviteUserToChannelResp().mergeFrom(r1);
        }

        public static InviteUserToChannelResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteUserToChannelResp) h.mergeFrom(new InviteUserToChannelResp(), r1);
        }

        public InviteUserToChannelResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteUserToChannelResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class IsDisableTextUserReq extends h {
        private static volatile IsDisableTextUserReq[] _emptyArray;
        public long sid;
        public long uid;

        public IsDisableTextUserReq() {
            clear();
        }

        public static IsDisableTextUserReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new IsDisableTextUserReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static IsDisableTextUserReq parseFrom(a r1) throws IOException {
            return new IsDisableTextUserReq().mergeFrom(r1);
        }

        public static IsDisableTextUserReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (IsDisableTextUserReq) h.mergeFrom(new IsDisableTextUserReq(), r1);
        }

        public IsDisableTextUserReq clear() {
            this.sid = 0;
            this.uid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.uid;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public IsDisableTextUserReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.uid = r3.readInt64();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.uid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class IsDisableTextUserResp extends h {
        private static volatile IsDisableTextUserResp[] _emptyArray;
        public int code;
        public boolean isDisableText;
        public String message;

        public IsDisableTextUserResp() {
            clear();
        }

        public static IsDisableTextUserResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new IsDisableTextUserResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static IsDisableTextUserResp parseFrom(a r1) throws IOException {
            return new IsDisableTextUserResp().mergeFrom(r1);
        }

        public static IsDisableTextUserResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (IsDisableTextUserResp) h.mergeFrom(new IsDisableTextUserResp(), r1);
        }

        public IsDisableTextUserResp clear() {
            this.code = 0;
            this.message = "";
            this.isDisableText = false;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            boolean r2 = this.isDisableText;
            if (r2 == true) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public IsDisableTextUserResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.isDisableText = r3.readBool();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            boolean r1 = this.isDisableText;
            if (r1 == false) goto L11;
            r3.writeBool(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class KickUserReq extends h {
        private static volatile KickUserReq[] _emptyArray;
        public String reason;
        public int seconds;
        public long sid;
        public long[] uids;

        public KickUserReq() {
            clear();
        }

        public static KickUserReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new KickUserReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static KickUserReq parseFrom(a r1) throws IOException {
            return new KickUserReq().mergeFrom(r1);
        }

        public static KickUserReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (KickUserReq) h.mergeFrom(new KickUserReq(), r1);
        }

        public KickUserReq clear() {
            this.sid = 0;
            this.uids = k.EMPTY_LONG_ARRAY;
            this.reason = "";
            this.seconds = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long[] r2 = this.uids;
            if (r2 == null) goto L15;
            if (r2.length <= 0) goto L15;
            int r3 = 0;
            int r4 = 0;
        L10:
            long[] r5 = this.uids;
            if (r3 >= r5.length) goto L13;
            r4 = r4 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r5[r3]);
            r3 = r3 + 1;
            goto L10
        L13:
            r0 = (r0 + r4) + (r5.length * 1);
        L15:
            if (this.reason.equals("") == true) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.reason);
        L17:
            int r6 = this.seconds;
            if (r6 != 0) goto L20;
            return r0;
        L20:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(4, r6);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public KickUserReq mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L45;
            if (r0 != 8) goto L7;
            this.sid = r7.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = k.getRepeatedFieldArrayLength(r7, 16);
            long[] r2 = this.uids;
            if (r2 != null) goto L36;
            int r3 = 0;
        L37:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L41;
            System.arraycopy(r2, 0, r5, 0, r3);
        L41:
            if (r3 >= (r4 - 1)) goto L43;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L41
        L43:
            r5[r3] = r7.readInt64();
            this.uids = r5;
            goto L2
        L36:
            r3 = r2.length;
            goto L37
        L9:
            if (r0 != 18) goto L11;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L21:
            if (r7.getBytesUntilLimit() <= 0) goto L23;
            r7.readInt64();
            r9 = r9 + 1;
            goto L21
        L23:
            r7.rewindToPosition(r8);
            long[] r10 = this.uids;
            if (r10 != null) goto L26;
            int r11 = 0;
        L27:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L30;
            System.arraycopy(r10, 0, r13, 0, r11);
        L30:
            if (r11 >= r12) goto L32;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L30
        L32:
            this.uids = r13;
            r7.popLimit(r6);
            goto L2
        L26:
            r11 = r10.length;
            goto L27
        L11:
            if (r0 != 26) goto L13;
            this.reason = r7.readString();
            goto L2
        L13:
            if (r0 != 32) goto L15;
            this.seconds = r7.readInt32();
            goto L2
        L15:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L45:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long[] r1 = this.uids;
            if (r1 == null) goto L14;
            if (r1.length <= 0) goto L14;
            int r2 = 0;
        L10:
            long[] r3 = this.uids;
            if (r2 >= r3.length) goto L14;
            r6.writeInt64(2, r3[r2]);
            r2 = r2 + 1;
        L14:
            if (this.reason.equals("") == true) goto L16;
            r6.writeString(3, this.reason);
        L16:
            int r4 = this.seconds;
            if (r4 == 0) goto L19;
            r6.writeInt32(4, r4);
        L19:
            super.writeTo(r6);
        }
    }

    public static final class KickUserResp extends h {
        private static volatile KickUserResp[] _emptyArray;
        public int code;
        public FailUser[] failUids;
        public String message;
        public long[] successUids;

        public KickUserResp() {
            clear();
        }

        public static KickUserResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new KickUserResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static KickUserResp parseFrom(a r1) throws IOException {
            return new KickUserResp().mergeFrom(r1);
        }

        public static KickUserResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (KickUserResp) h.mergeFrom(new KickUserResp(), r1);
        }

        public KickUserResp clear() {
            this.code = 0;
            this.message = "";
            this.successUids = k.EMPTY_LONG_ARRAY;
            this.failUids = FailUser.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            long[] r2 = this.successUids;
            int r3 = 0;
            if (r2 != null) goto L11;
        L17:
            FailUser[] r4 = this.failUids;
            if (r4 != null) goto L20;
        L27:
            return r0;
        L20:
            if (r4.length <= 0) goto L27;
        L21:
            FailUser[] r5 = this.failUids;
            if (r3 >= r5.length) goto L27;
            FailUser r6 = r5[r3];
            if (r6 == null) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(4, r6);
        L26:
            r3 = r3 + 1;
            goto L21
        L11:
            if (r2.length <= 0) goto L17;
            int r7 = 0;
            int r8 = 0;
        L13:
            long[] r9 = this.successUids;
            if (r7 >= r9.length) goto L16;
            r8 = r8 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r9[r7]);
            r7 = r7 + 1;
            goto L13
        L16:
            r0 = (r0 + r8) + (r9.length * 1);
            goto L17
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public KickUserResp mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L55;
            if (r0 != 8) goto L7;
            this.code = r7.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r7.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r7, 24);
            long[] r2 = this.successUids;
            if (r2 != null) goto L45;
            int r3 = 0;
        L46:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L50;
            System.arraycopy(r2, 0, r5, 0, r3);
        L50:
            if (r3 >= (r4 - 1)) goto L52;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L50
        L52:
            r5[r3] = r7.readInt64();
            this.successUids = r5;
            goto L2
        L45:
            r3 = r2.length;
            goto L46
        L11:
            if (r0 != 26) goto L13;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L30:
            if (r7.getBytesUntilLimit() <= 0) goto L32;
            r7.readInt64();
            r9 = r9 + 1;
            goto L30
        L32:
            r7.rewindToPosition(r8);
            long[] r10 = this.successUids;
            if (r10 != null) goto L35;
            int r11 = 0;
        L36:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L39;
            System.arraycopy(r10, 0, r13, 0, r11);
        L39:
            if (r11 >= r12) goto L41;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L39
        L41:
            this.successUids = r13;
            r7.popLimit(r6);
            goto L2
        L35:
            r11 = r10.length;
            goto L36
        L13:
            if (r0 != 34) goto L15;
            int r14 = k.getRepeatedFieldArrayLength(r7, 34);
            FailUser[] r15 = this.failUids;
            if (r15 != null) goto L20;
            int r16 = 0;
        L21:
            int r17 = r14 + r16;
            FailUser[] r18 = new FailUser[r17];
            if (r16 == 0) goto L25;
            System.arraycopy(r15, 0, r18, 0, r16);
        L25:
            if (r16 >= (r17 - 1)) goto L27;
            FailUser r19 = new FailUser();
            r18[r16] = r19;
            r7.readMessage(r19);
            r7.readTag();
            r16 = r16 + 1;
            goto L25
        L27:
            FailUser r20 = new FailUser();
            r18[r16] = r20;
            r7.readMessage(r20);
            this.failUids = r18;
            goto L2
        L20:
            r16 = r15.length;
            goto L21
        L15:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L55:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r7.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r7.writeString(2, this.message);
        L8:
            long[] r1 = this.successUids;
            int r2 = 0;
            if (r1 != null) goto L11;
        L16:
            FailUser[] r3 = this.failUids;
            if (r3 != null) goto L19;
        L26:
            super.writeTo(r7);
            return;
        L19:
            if (r3.length <= 0) goto L26;
        L20:
            FailUser[] r4 = this.failUids;
            if (r2 >= r4.length) goto L26;
            FailUser r5 = r4[r2];
            if (r5 == null) goto L25;
            r7.writeMessage(4, r5);
        L25:
            r2 = r2 + 1;
            goto L20
        L11:
            if (r1.length <= 0) goto L16;
            int r6 = 0;
        L13:
            long[] r8 = this.successUids;
            if (r6 >= r8.length) goto L16;
            r7.writeInt64(3, r8[r6]);
            r6 = r6 + 1;
            goto L13
        }
    }

    public static final class ReplyInviteUserToChannelReq extends h {
        private static volatile ReplyInviteUserToChannelReq[] _emptyArray;
        public long noticeId;
        public boolean replyResult;

        public ReplyInviteUserToChannelReq() {
            clear();
        }

        public static ReplyInviteUserToChannelReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ReplyInviteUserToChannelReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ReplyInviteUserToChannelReq parseFrom(a r1) throws IOException {
            return new ReplyInviteUserToChannelReq().mergeFrom(r1);
        }

        public static ReplyInviteUserToChannelReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ReplyInviteUserToChannelReq) h.mergeFrom(new ReplyInviteUserToChannelReq(), r1);
        }

        public ReplyInviteUserToChannelReq clear() {
            this.noticeId = 0;
            this.replyResult = false;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.noticeId;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            boolean r2 = this.replyResult;
            if (r2 == true) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ReplyInviteUserToChannelReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.noticeId = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.replyResult = r3.readBool();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.noticeId;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            boolean r1 = this.replyResult;
            if (r1 == false) goto L8;
            r6.writeBool(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class ReplyInviteUserToChannelResp extends h {
        private static volatile ReplyInviteUserToChannelResp[] _emptyArray;
        public int code;
        public String message;

        public ReplyInviteUserToChannelResp() {
            clear();
        }

        public static ReplyInviteUserToChannelResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ReplyInviteUserToChannelResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ReplyInviteUserToChannelResp parseFrom(a r1) throws IOException {
            return new ReplyInviteUserToChannelResp().mergeFrom(r1);
        }

        public static ReplyInviteUserToChannelResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ReplyInviteUserToChannelResp) h.mergeFrom(new ReplyInviteUserToChannelResp(), r1);
        }

        public ReplyInviteUserToChannelResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ReplyInviteUserToChannelResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }
}
