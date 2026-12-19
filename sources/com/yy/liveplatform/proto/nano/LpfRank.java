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
public interface LpfRank {

    public static final class GetRevenueHistoryRankMapReq extends h {
        private static volatile GetRevenueHistoryRankMapReq[] _emptyArray;
        public int count;
        public boolean needTotalSum;
        public int offset;
        public long[] uids;

        public GetRevenueHistoryRankMapReq() {
            clear();
        }

        public static GetRevenueHistoryRankMapReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetRevenueHistoryRankMapReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetRevenueHistoryRankMapReq parseFrom(a r1) throws IOException {
            return new GetRevenueHistoryRankMapReq().mergeFrom(r1);
        }

        public static GetRevenueHistoryRankMapReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetRevenueHistoryRankMapReq) h.mergeFrom(new GetRevenueHistoryRankMapReq(), r1);
        }

        public GetRevenueHistoryRankMapReq clear() {
            this.uids = k.EMPTY_LONG_ARRAY;
            this.offset = 0;
            this.count = 0;
            this.needTotalSum = false;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long[] r1 = this.uids;
            if (r1 != null) goto L5;
        L11:
            int r2 = this.offset;
            if (r2 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L14:
            int r3 = this.count;
            if (r3 == 0) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L17:
            boolean r4 = this.needTotalSum;
            if (r4 == true) goto L20;
            return r0;
        L20:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(4, r4);
        L5:
            if (r1.length <= 0) goto L11;
            int r5 = 0;
            int r6 = 0;
        L7:
            long[] r7 = this.uids;
            if (r5 >= r7.length) goto L10;
            r6 = r6 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r7[r5]);
            r5 = r5 + 1;
            goto L7
        L10:
            r0 = (r0 + r6) + (r7.length * 1);
            goto L11
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetRevenueHistoryRankMapReq mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L45;
            if (r0 != 8) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r7, 8);
            long[] r2 = this.uids;
            if (r2 != null) goto L37;
            int r3 = 0;
        L38:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L42;
            System.arraycopy(r2, 0, r5, 0, r3);
        L42:
            if (r3 >= (r4 - 1)) goto L44;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L42
        L44:
            r5[r3] = r7.readInt64();
            this.uids = r5;
            goto L2
        L37:
            r3 = r2.length;
            goto L38
        L7:
            if (r0 != 10) goto L9;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L22:
            if (r7.getBytesUntilLimit() <= 0) goto L24;
            r7.readInt64();
            r9 = r9 + 1;
            goto L22
        L24:
            r7.rewindToPosition(r8);
            long[] r10 = this.uids;
            if (r10 != null) goto L27;
            int r11 = 0;
        L28:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L31;
            System.arraycopy(r10, 0, r13, 0, r11);
        L31:
            if (r11 >= r12) goto L33;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L31
        L33:
            this.uids = r13;
            r7.popLimit(r6);
            goto L2
        L27:
            r11 = r10.length;
            goto L28
        L9:
            if (r0 != 16) goto L11;
            this.offset = r7.readInt32();
            goto L2
        L11:
            if (r0 != 24) goto L13;
            this.count = r7.readInt32();
            goto L2
        L13:
            if (r0 != 32) goto L15;
            this.needTotalSum = r7.readBool();
            goto L2
        L15:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L45:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            long[] r0 = this.uids;
            if (r0 != null) goto L5;
        L10:
            int r1 = this.offset;
            if (r1 == 0) goto L13;
            r5.writeInt32(2, r1);
        L13:
            int r2 = this.count;
            if (r2 == 0) goto L16;
            r5.writeInt32(3, r2);
        L16:
            boolean r3 = this.needTotalSum;
            if (r3 == false) goto L19;
            r5.writeBool(4, r3);
        L19:
            super.writeTo(r5);
            return;
        L5:
            if (r0.length <= 0) goto L10;
            int r4 = 0;
        L7:
            long[] r6 = this.uids;
            if (r4 >= r6.length) goto L10;
            r5.writeInt64(1, r6[r4]);
            r4 = r4 + 1;
            goto L7
        }
    }

    public static final class GetRevenueHistoryRankMapResp extends h {
        private static volatile GetRevenueHistoryRankMapResp[] _emptyArray;
        public int code;
        public String message;
        public Map<Long, RevenueHistoryRank> revenueHistoryRankMap;

        public GetRevenueHistoryRankMapResp() {
            clear();
        }

        public static GetRevenueHistoryRankMapResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetRevenueHistoryRankMapResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetRevenueHistoryRankMapResp parseFrom(a r1) throws IOException {
            return new GetRevenueHistoryRankMapResp().mergeFrom(r1);
        }

        public static GetRevenueHistoryRankMapResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetRevenueHistoryRankMapResp) h.mergeFrom(new GetRevenueHistoryRankMapResp(), r1);
        }

        public GetRevenueHistoryRankMapResp clear() {
            this.code = 0;
            this.message = "";
            this.revenueHistoryRankMap = null;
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
            Map<Long, RevenueHistoryRank> r2 = this.revenueHistoryRankMap;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + f.computeMapFieldSize(r2, 3, 3, 11);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetRevenueHistoryRankMapResp mergeFrom(a r10) throws IOException {
            g.c r8 = g.getMapFactory();
        L3:
            int r0 = r10.readTag();
            if (r0 == 0) goto L17;
            if (r0 != 8) goto L8;
            this.code = r10.readInt32();
            goto L3
        L8:
            if (r0 != 18) goto L10;
            this.message = r10.readString();
            goto L3
        L10:
            if (r0 != 26) goto L12;
            this.revenueHistoryRankMap = f.mergeMapEntry(r10, this.revenueHistoryRankMap, r8, 3, 11, new RevenueHistoryRank(), 8, 18);
            goto L3
        L12:
            if (k.parseUnknownField(r10, r0) == true) goto L3;
            return this;
        L17:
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
            Map<Long, RevenueHistoryRank> r1 = this.revenueHistoryRankMap;
            if (r1 == null) goto L11;
            f.serializeMapField(r4, r1, 3, 3, 11);
        L11:
            super.writeTo(r4);
        }
    }

    public static final class GetRevenueHistoryRankReq extends h {
        private static volatile GetRevenueHistoryRankReq[] _emptyArray;
        public int count;
        public boolean needTotalSum;
        public int offset;
        public long uid;

        public GetRevenueHistoryRankReq() {
            clear();
        }

        public static GetRevenueHistoryRankReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetRevenueHistoryRankReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetRevenueHistoryRankReq parseFrom(a r1) throws IOException {
            return new GetRevenueHistoryRankReq().mergeFrom(r1);
        }

        public static GetRevenueHistoryRankReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetRevenueHistoryRankReq) h.mergeFrom(new GetRevenueHistoryRankReq(), r1);
        }

        public GetRevenueHistoryRankReq clear() {
            this.uid = 0;
            this.offset = 0;
            this.count = 0;
            this.needTotalSum = false;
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
            int r2 = this.offset;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.count;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            boolean r4 = this.needTotalSum;
            if (r4 == true) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(4, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetRevenueHistoryRankReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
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
            if (r0 != 32) goto L13;
            this.needTotalSum = r3.readBool();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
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
            boolean r3 = this.needTotalSum;
            if (r3 == false) goto L14;
            r6.writeBool(4, r3);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class GetRevenueHistoryRankResp extends h {
        private static volatile GetRevenueHistoryRankResp[] _emptyArray;
        public int code;
        public String message;
        public RankItemWithUserInfo[] rankItemWithUserInfos;
        public long rankNumericTotalSum;

        public GetRevenueHistoryRankResp() {
            clear();
        }

        public static GetRevenueHistoryRankResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetRevenueHistoryRankResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetRevenueHistoryRankResp parseFrom(a r1) throws IOException {
            return new GetRevenueHistoryRankResp().mergeFrom(r1);
        }

        public static GetRevenueHistoryRankResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetRevenueHistoryRankResp) h.mergeFrom(new GetRevenueHistoryRankResp(), r1);
        }

        public GetRevenueHistoryRankResp clear() {
            this.code = 0;
            this.message = "";
            this.rankItemWithUserInfos = RankItemWithUserInfo.emptyArray();
            this.rankNumericTotalSum = 0;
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
            RankItemWithUserInfo[] r2 = this.rankItemWithUserInfos;
            if (r2 != null) goto L11;
        L19:
            long r3 = this.rankNumericTotalSum;
            if (r3 != 0) goto L22;
            return r0;
        L22:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(4, r3);
        L11:
            if (r2.length <= 0) goto L19;
            int r4 = 0;
        L13:
            RankItemWithUserInfo[] r5 = this.rankItemWithUserInfos;
            if (r4 >= r5.length) goto L19;
            RankItemWithUserInfo r6 = r5[r4];
            if (r6 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r6);
        L18:
            r4 = r4 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetRevenueHistoryRankResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L29;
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
            RankItemWithUserInfo[] r2 = this.rankItemWithUserInfos;
            if (r2 != null) goto L19;
            int r3 = 0;
        L20:
            int r4 = r1 + r3;
            RankItemWithUserInfo[] r5 = new RankItemWithUserInfo[r4];
            if (r3 == 0) goto L24;
            System.arraycopy(r2, 0, r5, 0, r3);
        L24:
            if (r3 >= (r4 - 1)) goto L26;
            RankItemWithUserInfo r7 = new RankItemWithUserInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L24
        L26:
            RankItemWithUserInfo r8 = new RankItemWithUserInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.rankItemWithUserInfos = r5;
            goto L2
        L19:
            r3 = r2.length;
            goto L20
        L11:
            if (r0 != 32) goto L13;
            this.rankNumericTotalSum = r6.readInt64();
            goto L2
        L13:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L29:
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
            RankItemWithUserInfo[] r1 = this.rankItemWithUserInfos;
            if (r1 != null) goto L11;
        L19:
            long r2 = this.rankNumericTotalSum;
            if (r2 == 0) goto L22;
            r6.writeInt64(4, r2);
        L22:
            super.writeTo(r6);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r3 = 0;
        L13:
            RankItemWithUserInfo[] r4 = this.rankItemWithUserInfos;
            if (r3 >= r4.length) goto L19;
            RankItemWithUserInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r6.writeMessage(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }
    }

    public static final class RankItemWithUserInfo extends h {
        private static volatile RankItemWithUserInfo[] _emptyArray;
        public long numeric;
        public int rank;
        public long uid;
        public LpfUser.UserInfo userInfo;

        public RankItemWithUserInfo() {
            clear();
        }

        public static RankItemWithUserInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new RankItemWithUserInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static RankItemWithUserInfo parseFrom(a r1) throws IOException {
            return new RankItemWithUserInfo().mergeFrom(r1);
        }

        public static RankItemWithUserInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (RankItemWithUserInfo) h.mergeFrom(new RankItemWithUserInfo(), r1);
        }

        public RankItemWithUserInfo clear() {
            this.uid = 0;
            this.rank = 0;
            this.numeric = 0;
            this.userInfo = null;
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
            int r2 = this.rank;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            long r3 = this.numeric;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(3, r3);
        L11:
            LpfUser.UserInfo r4 = this.userInfo;
            if (r4 != null) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(4, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public RankItemWithUserInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.rank = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.numeric = r3.readInt64();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            if (this.userInfo != null) goto L18;
            this.userInfo = new LpfUser.UserInfo();
        L18:
            r3.readMessage(this.userInfo);
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.rank;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            long r2 = this.numeric;
            if (r2 == 0) goto L11;
            r6.writeInt64(3, r2);
        L11:
            LpfUser.UserInfo r3 = this.userInfo;
            if (r3 == null) goto L14;
            r6.writeMessage(4, r3);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class RevenueHistoryRank extends h {
        private static volatile RevenueHistoryRank[] _emptyArray;
        public RankItemWithUserInfo[] rankItemWithUserInfos;
        public long rankNumericTotalSum;

        public RevenueHistoryRank() {
            clear();
        }

        public static RevenueHistoryRank[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new RevenueHistoryRank[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static RevenueHistoryRank parseFrom(a r1) throws IOException {
            return new RevenueHistoryRank().mergeFrom(r1);
        }

        public static RevenueHistoryRank parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (RevenueHistoryRank) h.mergeFrom(new RevenueHistoryRank(), r1);
        }

        public RevenueHistoryRank clear() {
            this.rankItemWithUserInfos = RankItemWithUserInfo.emptyArray();
            this.rankNumericTotalSum = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            RankItemWithUserInfo[] r1 = this.rankItemWithUserInfos;
            if (r1 != null) goto L5;
        L13:
            long r2 = this.rankNumericTotalSum;
            if (r2 != 0) goto L16;
            return r0;
        L16:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L5:
            if (r1.length <= 0) goto L13;
            int r3 = 0;
        L7:
            RankItemWithUserInfo[] r4 = this.rankItemWithUserInfos;
            if (r3 >= r4.length) goto L13;
            RankItemWithUserInfo r5 = r4[r3];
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
        public RevenueHistoryRank mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L23;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            RankItemWithUserInfo[] r2 = this.rankItemWithUserInfos;
            if (r2 != null) goto L15;
            int r3 = 0;
        L16:
            int r4 = r1 + r3;
            RankItemWithUserInfo[] r5 = new RankItemWithUserInfo[r4];
            if (r3 == 0) goto L20;
            System.arraycopy(r2, 0, r5, 0, r3);
        L20:
            if (r3 >= (r4 - 1)) goto L22;
            RankItemWithUserInfo r7 = new RankItemWithUserInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L20
        L22:
            RankItemWithUserInfo r8 = new RankItemWithUserInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.rankItemWithUserInfos = r5;
            goto L2
        L15:
            r3 = r2.length;
            goto L16
        L7:
            if (r0 != 16) goto L9;
            this.rankNumericTotalSum = r6.readInt64();
            goto L2
        L9:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L23:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            RankItemWithUserInfo[] r0 = this.rankItemWithUserInfos;
            if (r0 != null) goto L5;
        L13:
            long r1 = this.rankNumericTotalSum;
            if (r1 == 0) goto L16;
            r6.writeInt64(2, r1);
        L16:
            super.writeTo(r6);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r2 = 0;
        L7:
            RankItemWithUserInfo[] r3 = this.rankItemWithUserInfos;
            if (r2 >= r3.length) goto L13;
            RankItemWithUserInfo r4 = r3[r2];
            if (r4 == null) goto L12;
            r6.writeMessage(1, r4);
        L12:
            r2 = r2 + 1;
            goto L7
        }
    }
}
