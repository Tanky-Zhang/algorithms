package com.tanky.hot100.matrix;

public class SetMatrixZeroes {
    public void setZeroes(int[][] matrix) {
        // TODO：根据原矩阵中的零，将对应整行、整列置零。
        //throw new UnsupportedOperationException("待独立实现：73. 矩阵置零");

        int m = matrix.length;
        int n = matrix[0].length;

        boolean[] row = new boolean[m];
        boolean[] col = new boolean[n];

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == 0) {

                    row[i] = true;
                    col[j] = true;
                }

            }

        }

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (row[i] || col[j]) {

                    matrix[i][j] = 0;
                }

            }
        }

    }
}
