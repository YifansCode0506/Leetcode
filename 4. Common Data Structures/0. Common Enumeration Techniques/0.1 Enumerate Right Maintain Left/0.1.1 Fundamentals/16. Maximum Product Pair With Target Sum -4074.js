var maxProductPair = function(nums, target) {
    const pos = new Map();
    let bestI = -1;
    let bestJ = -1;

    for (let i = 0; i < nums.length; i++) {
        const x = nums[i];

        if (x * 2 === target) {
            continue;
        }

        const j = pos.get(target - x);

        if (j !== undefined && 
            (bestI < 0 || 
            x * (target - x) > nums[bestI] * (target - nums[bestI]))) {

            bestI = i;
            bestJ = j;
        }

        pos.set(x, i);
    }

    // 保证 nums[bestI] > nums[bestJ]
    if (bestI >= 0 && nums[bestI] < nums[bestJ]) {
        [bestI, bestJ] = [bestJ, bestI];
    }

    return [bestI, bestJ];
};