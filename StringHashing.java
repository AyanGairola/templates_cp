public class StringHashing {
    static class Hash{
        static final int MOD = (int)1e9+7;
        static final int BASE1 = 5689;
        static final int BASE2 = 8861;

        Pair[] hashes, pow;
        Hash(String s){
            int n = s.length();
            hashes = new Pair[n+1];
            pow = new Pair[n+1];
            hashes[0] = new Pair(0,0);
            pow[0] = new Pair(1, 1);

            for(int i = 0; i < n; i++){
                hashes[i+1] = new Pair(
                    (int)((1L * hashes[i].first * BASE1 + (s.charAt(i) -'a' + 1)) % MOD),
                    (int)((1L * hashes[i].second * BASE2 + (s.charAt(i) -'a' + 1)) % MOD)
                );

                pow[i+1] = new Pair(
                    (int)((1L * pow[i].first * BASE1) % MOD),
                    (int)((1L * pow[i].second * BASE2) % MOD)
                );
            }
        }
        Pair get(int l, int r){
            l++;
            r++;

            int hash1 = (int)((hashes[r].first - (1L * hashes[l-1].first * pow[r-l+1].first) % MOD + MOD) % MOD);
            int hash2 = (int)((hashes[r].second - (1L * hashes[l-1].second * pow[r-l+1].second) % MOD + MOD) % MOD);

            return new Pair(hash1, hash2);
        }
    }
    static class Pair{
        int first, second;
        Pair(int _first, int _second){
            this.first = _first;
            this.second = _second;
        }
        @Override
        public boolean equals(Object obj){
            if(this == obj) return true;
            if(!(obj instanceof Pair)) return false;
            Pair other = (Pair)obj;
            return this.first == other.first && this.second == other.second;
        }

        @Override
        public int hashCode(){
            return 31*first + second;
        }

    }

}

