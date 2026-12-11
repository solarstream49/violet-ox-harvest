package com.Qifrore4.Cinhul.domain.usecase

import com.Qifrore4.Cinhul.domain.model.Facing
import com.Qifrore4.Cinhul.domain.model.Train

class MoveTrainUseCase {
    operator fun invoke(train: Train, target: Int, facing: Facing): Train {
        val cells = ArrayList<Int>(train.cells.size)
        cells.add(target)
        cells.addAll(train.cells.dropLast(1))
        return Train(cells, facing)
    }
}
